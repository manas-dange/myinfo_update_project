package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PersonalDetailsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By formLoader = By.cssSelector("div.oxd-form-loader");
    private final By headingPersonalDetails = By.xpath("//h6[text()='Personal Details']");
    private final By txtFirstName = By.name("firstName");
    private final By txtMiddleName = By.name("middleName");
    private final By txtLastName = By.name("lastName");
    private final By btnSave = By.xpath("//h6[text()='Personal Details']/following::button[@type='submit'][1]");
    private final By toastSuccess = By.cssSelector("div.oxd-toast--success");
    private final By tabContactDetails = By.xpath("//a[text()='Contact Details']");
    private final By tabEmergencyContacts = By.xpath("//a[text()='Emergency Contacts']");

    public PersonalDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void waitForPageReady() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(headingPersonalDetails));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
    }

    private void clearAndType(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Keys selectAllKey = System.getProperty("os.name").toLowerCase().contains("mac")
                ? Keys.COMMAND : Keys.CONTROL;
        element.sendKeys(Keys.chord(selectAllKey, "a"));
        element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(value);
    }

    public void updateFullName(String firstName, String middleName, String lastName) {
        waitForPageReady();
        clearAndType(txtFirstName, firstName);
        clearAndType(txtMiddleName, middleName);
        clearAndType(txtLastName, lastName);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
        wait.until(ExpectedConditions.elementToBeClickable(btnSave)).click();
    }

    public boolean isSuccessToastDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(toastSuccess)).isDisplayed();
    }

    public String getFirstNameValue() {
        waitForPageReady();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtFirstName)).getAttribute("value");
    }

    public String getLastNameValue() {
        waitForPageReady();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtLastName)).getAttribute("value");
    }

    public void goToContactDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(tabContactDetails)).click();
    }

    public void goToEmergencyContacts() {
        wait.until(ExpectedConditions.elementToBeClickable(tabEmergencyContacts)).click();
    }
}
