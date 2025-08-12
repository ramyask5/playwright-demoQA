package testPackage;

import basepackage.Baseclass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pompackage.RegistrationPage;
import utils.FormData;
import utils.ReadConfig;

import java.util.LinkedHashMap;
import java.util.Map;

public class RegistrationTest extends Baseclass {
    @Test
    public void fillAndSubmitForm() {
        ReadConfig readConfig=new ReadConfig();
        String fname =FormData.getFirstName();
        String lname = FormData.getLastName();
        String email = FormData.getEmail();
        String mobile = FormData.getMobileNum();
        String gender = FormData.getGender();

        String address = FormData.getAddress();
        String dob = readConfig.getDob();
        String subjects = readConfig.getSubjects();
        String hobbies = readConfig.getHobbies();
        String picture =readConfig.getPicture();
        String stateCity = readConfig.getStateCity();

        RegistrationPage form = new RegistrationPage(page);
        form.navigateToForm();
        form.fillUserDetail(fname,lname,email,mobile);
        form.selectGender();
        //form.selectGender(gender);
        form.setDOB();
        form.addSubject(subjects);
        form.selectHobbies();
        form.uploadFile( "C:/Users/Microsoft/IdeaProjects/PlaywrightdemoQA/src/test/resources/image1.jpg");
        //form.uploadFile(System.getProperty("user.dir") + "/src/test/resources/test.jpg");
        form.fillAddress(address);
        form.selectStateCity("NCR", "Delhi");

        form.submitForm();
        form.logConfirmationTableValues();
       // Assert.assertTrue(form.verifyModalTitle("Thanks for submitting the form"));

        Assert.assertEquals(form.verifyModalTitle(),
                "Thanks for submitting the form",
                "Confirmation text mismatch!");

        Map<String, String> expectedData = new LinkedHashMap<>();
        expectedData.put("Student Name", fname + " " + lname);
        expectedData.put("Student Email", email);
        expectedData.put("Gender", gender);
        expectedData.put("Mobile", mobile);
        expectedData.put("Date of Birth", dob);
        expectedData.put("Subjects", subjects);
        expectedData.put("Hobbies", hobbies);
        expectedData.put("Picture", picture);
        expectedData.put("Address", address);
        expectedData.put("State and City", stateCity);


        for (Map.Entry<String, String> entry : expectedData.entrySet()) {
            String actualValue = page.locator("//td[text()='" + entry.getKey() + "']/following-sibling::td")
                    .textContent().trim();

            if (actualValue.equals(entry.getValue())) {
                System.out.println("pass " + entry.getKey() + " matched: " + actualValue);
            } else {
                System.out.println("fail " + entry.getKey() + " mismatch. Expected: "
                        + entry.getValue() + ", Found: " + actualValue);
            }
        }
    }

}
