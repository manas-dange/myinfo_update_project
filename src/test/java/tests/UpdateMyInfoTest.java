package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ContactDetailsPage;
import pages.EmergencyContactsPage;
import pages.NavigationBar;
import pages.PersonalDetailsPage;
import utils.ExtentManager;

public class UpdateMyInfoTest extends BaseTest {

    @DataProvider(name = "personalDetailsData")
    public Object[][] getPersonalDetailsData() {
        return new Object[][]{
                {"Aarav", "Kiran", "Sharma"}
        };
    }

    @DataProvider(name = "contactDetailsData")
    public Object[][] getContactDetailsData() {
        return new Object[][]{
                {"42 MG Road", "Pune", "Maharashtra", "411001", "9876543210", "aarav.sharma@example.com"}
        };
    }

    @DataProvider(name = "emergencyContactsData")
    public Object[][] getEmergencyContactsData() {
        return new Object[][]{
                {"Rohan Sharma", "Brother", "9123456780"}
        };
    }

    @Test(priority = 1, dataProvider = "personalDetailsData")
    public void testUpdatePersonalDetails(String firstName, String middleName, String lastName) {
        NavigationBar nav = new NavigationBar(driver);
        nav.openMyInfo();
        ExtentManager.getTest().log(Status.INFO, "Navigated to My Info -> Personal Details");

        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage(driver);
        personalDetailsPage.updateFullName(firstName, middleName, lastName);
        personalDetailsPage.clickSave();
        ExtentManager.getTest().log(Status.INFO, "Updated Personal Details for: " + firstName + " " + lastName);

        Assert.assertTrue(personalDetailsPage.isSuccessToastDisplayed(),
                "Expected success toast after saving Personal Details.");

        driver.navigate().refresh();
        Assert.assertEquals(personalDetailsPage.getFirstNameValue(), firstName,
                "First Name did not persist after refresh.");
        Assert.assertEquals(personalDetailsPage.getLastNameValue(), lastName,
                "Last Name did not persist after refresh.");
    }

    @Test(priority = 2, dataProvider = "contactDetailsData")
    public void testUpdateContactDetails(String street1, String city, String state,
                                         String zipCode, String mobile, String workEmail) {
        NavigationBar nav = new NavigationBar(driver);
        nav.openMyInfo();

        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage(driver);
        personalDetailsPage.goToContactDetails();
        ExtentManager.getTest().log(Status.INFO, "Navigated to My Info -> Contact Details");

        ContactDetailsPage contactDetailsPage = new ContactDetailsPage(driver);
        contactDetailsPage.updateAddress(street1, city, state, zipCode);
        contactDetailsPage.updateMobileAndEmail(mobile, workEmail);
        contactDetailsPage.clickSave();
        ExtentManager.getTest().log(Status.INFO, "Updated Contact Details for city: " + city);

        Assert.assertTrue(contactDetailsPage.isSuccessToastDisplayed(),
                "Expected success toast after saving Contact Details.");

        driver.navigate().refresh();
        Assert.assertEquals(contactDetailsPage.getStreet1Value(), street1,
                "Street 1 did not persist after refresh.");
        Assert.assertEquals(contactDetailsPage.getCityValue(), city,
                "City did not persist after refresh.");
        Assert.assertEquals(contactDetailsPage.getMobileValue(), mobile,
                "Mobile number did not persist after refresh.");
    }

    @Test(priority = 3, dataProvider = "emergencyContactsData")
    public void testAddEmergencyContact(String name, String relationship, String mobile) {
        NavigationBar nav = new NavigationBar(driver);
        nav.openMyInfo();

        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage(driver);
        personalDetailsPage.goToEmergencyContacts();
        ExtentManager.getTest().log(Status.INFO, "Navigated to My Info -> Emergency Contacts");

        EmergencyContactsPage emergencyContactsPage = new EmergencyContactsPage(driver);
        emergencyContactsPage.addEmergencyContact(name, relationship, mobile);
        ExtentManager.getTest().log(Status.INFO, "Added Emergency Contact: " + name);

        Assert.assertTrue(emergencyContactsPage.isSuccessToastDisplayed(),
                "Expected success toast after saving Emergency Contact.");
        Assert.assertTrue(emergencyContactsPage.isContactPresent(name),
                "Added emergency contact '" + name + "' was not found in the table.");
    }
}
