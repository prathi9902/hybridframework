package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Orangepractice {
	WebDriver driver;
    WebDriverWait wait;

    public Orangepractice(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---- Locators ----
    By firstName = By.name("username");
    By lastName = By.name("password");
    By login = By.xpath("//button[@type='submit']");
    
    By Admin = By.xpath("//a[@class='oxd-main-menu-item active']");
    
    By Userrole = By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']");
    
    By EmployeeName = By.xpath("//input[@placeholder='Type for hints...']");
    
    By Status = By.xpath("//div[normalize-space()='-- Select --']/following::i[2]");


    
    
    
    
    //Field input
    public void enterfirstName(String value){
        
        driver.findElement(firstName).sendKeys(value);}
        	
        public void enterlastName(String value) {
        	
        	driver.findElement(lastName).sendKeys(value);
        }
        
        public void clicklogin() {
        	driver.findElement(login).click();}
         public void Adminnavigation() {
        	 driver.findElement(Admin).click();
         }
        
}