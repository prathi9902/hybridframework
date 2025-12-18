package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.LoginDemopage;
import pageobjects.LoginDropdown;

public class DropdownSauce extends BaseTest {
	
	
	@Test
	public void Demo() throws InterruptedException {
	test = extent.createTest("Orangesource Login Test");
    log.info("Starting Orangesource Login Test");

    // Page object class
    LoginDemopage login = new LoginDemopage(driver);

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
	}

}
