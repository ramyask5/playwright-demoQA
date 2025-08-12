package testPackage;

import basepackage.Baseclass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pompackage.RegistrationPage;
import utils.FormData;

import java.util.LinkedHashMap;
import java.util.Map;

public class RegistrationTest extends Baseclass {
    @Test
    public void fillAndSubmitForm() {
        FormData formData=new FormData();


        String fname =formData.getFirstName();
        String lname = formData.getLastName();
        String email = formData.getEmail();
        String mobile = formData.getMobileNum();
        String gender = formData.getGender();

        String address = formData.getAddress();
        String dob = "April,1990";
        String subjects = "Maths";
        String hobbies = "Sports, Reading";
        String picture = "20250730_OBGA.";
        String stateCity = "NCR Delhi";

        RegistrationPage form = new RegistrationPage(page);
        form.navigateToForm();
        form.fillUserDetail(fname,lname,email,mobile);
        form.selectGender();
        //form.selectGender(gender);
        form.setDOB("1990","April","20");
        form.addSubject("Maths");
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

        // Loop through table rows in the confirmation modal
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
