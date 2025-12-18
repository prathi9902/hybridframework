package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.Practicepage;
import utils.ExcelUtil2;

public class FristPractice extends BaseTest {

   /* @Test
    public void loginTest() {
    	test = extent.createTest("Demo Login Test");
        log.info("Starting Demo QA Login Test");

        

        String username = ExcelUtil.getCellData("Sheet1", 1, 0);
        String password = ExcelUtil.getCellData("Sheet1", 1, 1);
        LoginPage login = new LoginPage(driver);
        log.info("Entering username");
        login.enterUsername(username);
        log.info("Entering password");
        login.enterPassword(password);
        log.info("Clicking login button");
        login.clickLogin();
        // Validation
        Assert.assertEquals(driver.getTitle(),"");
        test.pass("Login successful");
        log.info("Login successful");
    }
}*/




@Test
public void formTest() throws InterruptedException {

	  test = extent.createTest("Demo QA Form Test");
    log.info("Starting Student Registration Form Test");

      ExcelUtil2 excel = new ExcelUtil2("FormData");
      int rows = excel.getRowCount();

      for (int i = 1; i < rows; i++) {

    	  Practicepage form = new Practicepage(driver);

          form.enterFirstName(excel.getCellData(i, 0));
          form.enterLastName(excel.getCellData(i, 1));
          form.enterEmail(excel.getCellData(i, 2));
          form.enterGender(excel.getCellData(i, 3));
          form.enterMobileNo(excel.getCellData(i, 4));

          // ---- FIXED: DOB from Excel ----
          String dobValue = excel.getCellData(i, 5);  // ensure column 5 has DOB
          form.enterDob(dobValue);

          // Subjects
          form.enterSubject(excel.getCellData(i, 6));
          form.enterSubject(excel.getCellData(i, 7));

          form.enterHobbies(excel.getCellData(i, 8));
          form.UploadPic(excel.getCellData(i, 9));
          form.enterAddress(excel.getCellData(i, 10));
          form.enterState(excel.getCellData(i, 11));
          form.enterCity(excel.getCellData(i, 12));

          form.clickSubmit();

          Assert.assertEquals(driver.getTitle(), "DEMOQA");
          test.pass("Form submitted successfully");
          log.info("Form submitted successfully");
      }

}
}
