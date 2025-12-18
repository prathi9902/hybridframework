package pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EightTwel {

	WebDriver driver;
    WebDriverWait wait;

    public EightTwel(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // locators
    By Username = By.name("username");
    By Password = By.name("password");
    By Login = By.xpath("//button[@type='submit']");
    By Admin = By.xpath("//span[text()='Admin']");
    By Systemuser = By.xpath("//label[text()='Username']/following::input[1]");
    By Userrole = By.xpath("//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')]");
    By UserroleAdmin = By.xpath("//span[text()='Admin']");
    By Employeename = By.xpath("//input[@placeholder='Type for hints...']");
    By Status = By.xpath("//label[text()='Status']/following::div[contains(@class,'oxd-select-text')]");
    By Statusenabled = By.xpath("//span[text()='Enabled']");
    By Searchbutton = By.xpath("//button[@type='submit']");

    // actions

    public void Enterusername(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Username)).sendKeys(value);
    }

    public void Enterpassword(String value) {
        driver.findElement(Password).sendKeys(value);
    }

    public void Clicklogin() {
        driver.findElement(Login).click();
    }

    public void ClickAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(Admin)).click();
    }

    public void Entersystemuser(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Systemuser)).sendKeys(value);
    }

    public void Dropdownuserrole() {
        wait.until(ExpectedConditions.elementToBeClickable(Userrole)).click();
    }

    public void DropdownadminOption() {
        wait.until(ExpectedConditions.elementToBeClickable(UserroleAdmin)).click();
    }

    public void EnterEmployeeName(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Employeename)).sendKeys(value);
    }

    public void EnterStatus() {
        wait.until(ExpectedConditions.elementToBeClickable(Status)).click();
    }

    public void Statusenable() {
        wait.until(ExpectedConditions.elementToBeClickable(Statusenabled)).click();
    }

    public void Searchbutton() {
        driver.findElement(Searchbutton).click();
    }
}