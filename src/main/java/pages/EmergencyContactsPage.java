package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class EmergencyContactsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By formLoader = By.cssSelector("div.oxd-form-loader");
    private final By headingAssignedContacts = By.xpath("//h6[text()='Assigned Emergency Contacts']");
    private final By btnAdd = By.xpath("//h6[text()='Assigned Emergency Contacts']/following-sibling::button");
    private final By txtName = By.xpath("//label[text()='Name']/../following-sibling::div/input");
    private final By txtRelationship = By.xpath("//label[text()='Relationship']/../following-sibling::div/input");
    private final By txtMobile = By.xpath("//label[text()='Mobile']/../following-sibling::div/input");
    private final By btnSave = By.xpath("//button[@type='submit']");
    private final By toastSuccess = By.cssSelector("div.oxd-toast--success");
    private final By contactRows = By.cssSelector("div.oxd-table-body div.oxd-table-card");

    public EmergencyContactsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void waitForPageReady() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(headingAssignedContacts));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
    }

    public void clickAdd() {
        waitForPageReady();
        wait.until(ExpectedConditions.elementToBeClickable(btnAdd)).click();
    }

    public void enterEmergencyContact(String name, String relationship, String mobile) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(txtName)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(txtRelationship)).sendKeys(relationship);
        wait.until(ExpectedConditions.visibilityOfElementLocated(txtMobile)).sendKeys(mobile);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
        wait.until(ExpectedConditions.elementToBeClickable(btnSave)).click();
    }

    public void addEmergencyContact(String name, String relationship, String mobile) {
        clickAdd();
        enterEmergencyContact(name, relationship, mobile);
        clickSave();
    }

    public boolean isSuccessToastDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(toastSuccess)).isDisplayed();
    }

    public boolean isContactPresent(String name) {
        waitForPageReady();
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(contactRows));
        for (WebElement row : rows) {
            if (row.getText().contains(name)) {
                return true;
            }
        }
        return false;
    }
}
