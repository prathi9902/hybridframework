package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.EightTwel;

public class twelveeight extends BaseTest {
	@Test
	public void twelveeight() throws InterruptedException  {
	test = extent.createTest("Orangesource Login Test");
    log.info("Starting Orangesource Login Test");

    EightTwel Log = new EightTwel(driver);

    Log.Enterusername("Admin");
    Log.Enterpassword("admin123");
    Log.Clicklogin();

    Log.ClickAdmin();
    
    Thread.sleep(5000);

    Log.Entersystemuser("Vanita");
    
    Thread.sleep(5000);

    Log.Dropdownuserrole();
    Log.DropdownadminOption();

    Thread.sleep(5000);
    Log.EnterEmployeeName("Orange Test");

    Log.EnterStatus();
    Thread.sleep(5000);
    Log.Statusenable();

    Log.Searchbutton();
}
}

	/*@Test
    public void verifyOrangeHRMUserSearch() {

        test = extent.createTest("OrangeHRM User Search Test");
        log.info("Starting OrangeHRM User Search Test");

        EightTwel logPage = new EightTwel(driver);

        String username = "Admin";
        String password = "admin123";
        String systemUser = "Vanita";
        String employeeName = "Orange Test";

        log.info("Entering username");
        logPage.Enterusername(username);

        logPage.Enterpassword(password);
        logPage.Clicklogin();

        log.info("Entering System User");
        logPage.Entersystemuser(systemUser);

        log.info("Selecting User Role - Admin");
        logPage.DropdownadminOption();

        log.info("Selecting Employee Name");
        logPage.DropdownUserrole(employeeName);
        
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //wait.until(ExpectedConditions.elementToBeClickable(DropdownadminOption)).click();
        //wait.until(ExpectedConditions.elementToBeClickable(DropdownUserrole)).click();

        log.info("Selecting Status");
        logPage.EnterStatus();
        logPage.Statusenable();

        log.info("Clicking Search button");
        logPage.Seachbtton();
    }
}*/