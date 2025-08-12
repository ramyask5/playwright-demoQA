package basepackage;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Baseclass {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    public Page page;

    @Parameters("browser")
    @BeforeMethod
    public void browserSetUp(String browserName) {
        playwright = Playwright.create();

        if (browserName.equalsIgnoreCase("chrome")) {

            browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions()
                            .setChannel("chrome")
                            .setHeadless(false));
        } else if (browserName.equalsIgnoreCase("firefox")) {
            // Launch Firefox browser
            browser = playwright.firefox()
                    .launch(new BrowserType.LaunchOptions()
                            .setHeadless(false));
        } else {
            throw new IllegalArgumentException("Invalid browser name: " + browserName);
        }

        context = browser.newContext();
        page = context.newPage();
    }

    @AfterMethod
    public void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}