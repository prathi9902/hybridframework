package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.LoginDemopage;
import pageobjects.LoginDropdown;



public class DropdownLogin extends BaseTest {


	@Test
	public void Demo() throws InterruptedException {
	test = extent.createTest("Orangesource Login Test");
    log.info("Starting Orangesource Login Test");

    // Page object class
    LoginDropdown login = new LoginDropdown(driver);

    // Test data
   String firstName = "Admin";
    String lastName  = "admin123";
    String firstname1  = "Hello";
    String middleName = "van";
    String lastName1 = "Krishna";


    log.info("Entering first name");
    login.enterfirstName(firstName);

    log.info("Entering last name");
    login.enterlastName(lastName);

    log.info("Clicking login button");
    login.clicklogin();
    
    Thread.sleep(10000);

    //log.info("Login submitted successfully");
    log.info("Clicking login PM button");
    login.clickPM();

    log.info("Clicking login clickaddbutton ");
    login.clickaddbutton();
    
    //Clickfristname ,Clickmiddlename ,ClicklastName1 ,clicksaveButton-methods name
    
    login.Clickfristname(firstname1);
    
    login.Clickmiddlename(middleName);
    login.ClicklastName1(lastName1);
    
    Thread.sleep(5000);
    login.clicksaveButton();
    
    Thread.sleep(5000);
    
    login.clickPM1();
    
    Thread.sleep(5000);
    
    //login.clickEmployeeInfo();
    
    login.searchEmployeeName(firstname1);
    
    Thread.sleep(5000);
    
    login.Searchbutton();
    
}

}