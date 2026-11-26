package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactDetailsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By formLoader = By.cssSelector("div.oxd-form-loader");
    private final By headingContactDetails = By.xpath("//h6[text()='Contact Details']");
    private final By txtStreet1 = By.xpath("//label[text()='Street 1']/../following-sibling::div/input");
    private final By txtCity = By.xpath("//label[text()='City']/../following-sibling::div/input");
    private final By txtState = By.xpath("//label[text()='State/Province']/../following-sibling::div/input");
    private final By txtZipCode = By.xpath("//label[text()='Zip/Postal Code']/../following-sibling::div/input");
    private final By txtMobile = By.xpath("//label[text()='Mobile']/../following-sibling::div/input");
    private final By txtWorkEmail = By.xpath("//label[text()='Work Email']/../following-sibling::div/input");
    private final By btnSave = By.xpath("//button[@type='submit']");
    private final By toastSuccess = By.cssSelector("div.oxd-toast--success");

    public ContactDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void waitForPageReady() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(headingContactDetails));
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

    public void updateAddress(String street1, String city, String state, String zipCode) {
        waitForPageReady();
        clearAndType(txtStreet1, street1);
        clearAndType(txtCity, city);
        clearAndType(txtState, state);
        clearAndType(txtZipCode, zipCode);
    }

    public void updateMobileAndEmail(String mobile, String workEmail) {
        waitForPageReady();
        clearAndType(txtMobile, mobile);
        clearAndType(txtWorkEmail, workEmail);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
        wait.until(ExpectedConditions.elementToBeClickable(btnSave)).click();
    }

    public boolean isSuccessToastDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(toastSuccess)).isDisplayed();
    }

    public String getStreet1Value() {
        waitForPageReady();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtStreet1)).getAttribute("value");
    }

    public String getCityValue() {
        waitForPageReady();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtCity)).getAttribute("value");
    }

    public String getMobileValue() {
        waitForPageReady();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtMobile)).getAttribute("value");
    }
}
