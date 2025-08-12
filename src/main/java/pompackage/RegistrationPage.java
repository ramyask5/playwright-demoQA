package pompackage;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.Assert;

import java.nio.file.Paths;
import java.util.regex.Pattern;

public class RegistrationPage {
    private Page page;

    private final Locator firstNameInput;
    private final Locator lastNameInput;
    private final Locator emailInput;
    private final Locator maleGenderRadio;
    private final Locator mobileInput;
    private final Locator dateOfBirthInput;
    private final Locator yearDropdown;
    private final Locator monthDropdown;
    private final Locator april20Option;
    private final Locator subjectsInput;
    private final Locator sportsCheckbox;
    private final Locator readingCheckbox;
    private final Locator uploadPictureButton;
    private final Locator addressInput;
    private final Locator stateDropdown;
    private final Locator stateOptionNCR;
    private final Locator cityDropdown;
    private final Locator cityOptionDelhi;
    private final Locator submitButton;
    private final Locator confirmationText;

    public RegistrationPage(Page page) {
        this.page = page;

        firstNameInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name"));
        lastNameInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name"));
        emailInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("name@example.com"));
        maleGenderRadio = page.getByText("Male", new Page.GetByTextOptions().setExact(true));
        mobileInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Mobile Number"));
        dateOfBirthInput = page.locator("#dateOfBirthInput");
        yearDropdown = page.locator(".react-datepicker__year-select");
        monthDropdown = page.locator(".react-datepicker__month-select");
        april20Option = page.locator(".react-datepicker__day--020:not(.react-datepicker__day--outside-month)");
        subjectsInput = page.locator("#subjectsInput");
        sportsCheckbox = page.locator("#hobbies-checkbox-1");
        readingCheckbox = page.locator("#hobbies-checkbox-2");
        uploadPictureButton = page.locator("#uploadPicture");
        //uploadPictureButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Select picture"));
        addressInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Current Address"));
        stateDropdown = page.locator("#state svg");
        stateOptionNCR = page.getByText("NCR", new Page.GetByTextOptions().setExact(true));
        cityDropdown = page.locator("#city svg");
        cityOptionDelhi = page.getByText("Delhi", new Page.GetByTextOptions().setExact(true));
        submitButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit"));
        confirmationText = page.getByText("Thanks for submitting the form");
    }

    public void navigateToForm() {
        page.navigate("https://demoqa.com/automation-practice-form");
        page.evaluate("document.querySelector('footer').remove()");
        page.evaluate("document.querySelector('#fixedban').remove()");

    }

    public void fillUserDetail(String fName, String lName,String emailValue,String number) {
        firstNameInput.fill(fName);
        lastNameInput.fill(lName);
       emailInput.fill(emailValue);
        mobileInput.fill(number);
    }

    public void selectGender() {
        maleGenderRadio.click();
    }


    public void setDOB(String year, String month, String day) {
        dateOfBirthInput.click();
        yearDropdown.click();
        monthDropdown.click();
        april20Option.click();
    }

    public void addSubject(String subject) {
        subjectsInput.click();
        subjectsInput.type(subject);
        page.locator(".subjects-auto-complete__menu").waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        page.keyboard().press("Enter");
        page.waitForTimeout(500);
    }

    public void selectHobbies() {
        sportsCheckbox.check(new Locator.CheckOptions().setForce(true));
        readingCheckbox.check(new Locator.CheckOptions().setForce(true));

    }

    public void uploadFile(String filePath) {
        uploadPictureButton.setInputFiles(Paths.get(filePath));
    }

    public void fillAddress(String address) {
        addressInput.fill(address);
    }

    public void selectStateCity(String state, String city) {
        stateDropdown.click();
        stateOptionNCR.click();
        cityDropdown.click();
        cityOptionDelhi.click();
    }

    public void submitForm() {
        submitButton.scrollIntoViewIfNeeded();
        submitButton.click();
        confirmationText.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(10000)); // wait 10s
        //submitButton.click();
    }

    public String verifyModalTitle() {
        return confirmationText.textContent().trim();
        //return confirmationText.isVisible();
    }
    public void logConfirmationTableValues() {
        // Wait for modal to appear
        page.locator("#example-modal-sizes-title-lg").waitFor();

        // Target all rows inside the table
        Locator rows = page.locator(".table-responsive table tbody tr");

        int rowCount = rows.count();
        System.out.println("===== Confirmation Table Values =====");
        for (int i = 0; i < rowCount; i++) {
            String label = rows.nth(i).locator("td").nth(0).innerText().trim();
            String value = rows.nth(i).locator("td").nth(1).innerText().trim();
            System.out.println(label + " : " + value);
        }
    }

}
