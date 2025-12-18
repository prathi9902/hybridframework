package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginDropdown  {
	WebDriver driver;
    WebDriverWait wait;

    public LoginDropdown(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---- Locators ----
    By firstName = By.name("username");
    By lastName = By.name("password");
    By login = By.xpath("//button[@type='submit']");
    By PIM = By.xpath("//span[text()='PIM']");
    By addbutton = By.xpath("//div[@class='orangehrm-header-container']//button[1]");
    By fristname = By.xpath("//input[@name='firstName']");
    By middleName = By.xpath("//input[@name='middleName']");
    By lastName1 = By.xpath("//input[@name='lastName']");
    //By employeeID = By.xpath("//label[text()='Employee Id']/following::input[1]");
    By saveButton = By.xpath("//button[normalize-space()='Save']");
    
    By PIM1 = By.xpath("//span[text()='PIM']");
    
    By EmployeeInfo = By.xpath("//div[@class='oxd-table-filter-header']");
    
    By EmployeeName = By.xpath("(//div[starts-with(@class, 'oxd-autocomplete-text-input')])[1]//input");
    
    By Searchbutton = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']");



// ---- Field Inputs ----
public void enterfirstName(String value){
    
    driver.findElement(firstName).sendKeys(value);}
    	
    public void enterlastName(String value) {
    	
    	driver.findElement(lastName).sendKeys(value);
    }
    
    public void clicklogin() {
    	driver.findElement(login).click();}
    
    public void clickPM() {
    	driver.findElement(PIM).click();}
    
    public void clickaddbutton() {
    	driver.findElement(addbutton).click();}
    
    public void Clickfristname(String value) {
    	driver.findElement(fristname).sendKeys(value);}
    public void Clickmiddlename(String value) {
    	driver.findElement(middleName).sendKeys(value);}
    public void ClicklastName1(String value) {
    	driver.findElement(lastName1).sendKeys(value);}
    
    public void clicksaveButton() {
    	driver.findElement(saveButton).click();}
    
    public void clickPM1() {
    	driver.findElement(PIM1).click();
    	
    	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
    	//WebElement dropdownElement = driver.findElement(By.id("dropdown"));
    }
    
    public void clickEmployeeInfo() {
    	driver.findElement(EmployeeInfo).click();
    	
    	WebElement dropdownElement = driver.findElement(By.xpath("EmployeeInfo"));
    }
    
    public void searchEmployeeName(String value) {
    	
    	driver.findElement(EmployeeName).sendKeys(value);
    }
    
    public void Searchbutton() {
    	driver.findElement(Searchbutton).click();
    }
    
    }
    



		