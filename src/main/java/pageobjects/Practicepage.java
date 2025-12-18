package pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practicepage {
	WebDriver driver;
    WebDriverWait wait;

    public Practicepage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---- Locators ----
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");
    By genderMale = By.xpath("//label[text()='Male']");
    By genderFemale = By.xpath("//label[text()='Female']");
    By mobileNumber = By.id("userNumber");
    By dobInput = By.id("dateOfBirthInput");

    By subjectInput = By.id("subjectsInput");

    By hobbySports = By.xpath("//label[text()='Sports']");
    By hobbyReading = By.xpath("//label[text()='Reading']");
    By hobbyMusic = By.xpath("//label[text()='Music']");

    By uploadPic = By.id("uploadPicture");
    By currentAddress = By.id("currentAddress");

    By stateInput = By.id("react-select-3-input");
    By cityInput = By.id("react-select-4-input");

    By submitBtn = By.id("submit");


    // ---- Remove Ads (main fix for click interception) ----
    public void removeAds() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("document.querySelectorAll('iframe').forEach(e => e.remove());");
            js.executeScript("document.querySelectorAll('#adplus-anchor').forEach(e => e.remove());");
        } catch (Exception e) {}
    }


    // ---- Field Inputs ----
    public void enterFirstName(String value){
        removeAds();
        driver.findElement(firstName).sendKeys(value);
    }

    public void enterLastName(String value){
        removeAds();
        driver.findElement(lastName).sendKeys(value);
    }

    public void enterEmail(String value){
        removeAds();
        driver.findElement(email).sendKeys(value);
    }

    public void enterGender(String gender){
    	try {
            // Close ad iframe if present
            List<WebElement> iframes = driver.findElements(By.xpath("//iframe[contains(@id,'google_ads')]"));
            if (iframes.size() > 0) {
                driver.switchTo().frame(iframes.get(0));
                WebElement closeAd = driver.findElement(By.xpath("//div[contains(@id,'dismiss-button')]"));
                closeAd.click();
                driver.switchTo().defaultContent();
                Thread.sleep(500);
            }
        } catch (Exception e) {
            driver.switchTo().defaultContent();
        }

        WebElement genderOption = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//label[text()='" + gender + "']")) );
        genderOption.click();
    }

    public void enterMobileNo(String value){
        removeAds();
        driver.findElement(mobileNumber).sendKeys(value);
    }


    // ------------ FIXED DOB METHOD -------------
    public void enterDob(String dobValue) throws InterruptedException{

    	removeAds(); // always clean UI first

    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	    WebElement dobField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dateOfBirthInput")));
    	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dobField);
    	    Thread.sleep(500);

    	    // Click again fresh (old element becomes stale after calendar opens)
    	    dobField.click();

    	    // Wait for the field to become active & reattach
    	    WebElement refreshedDob = wait.until(ExpectedConditions.elementToBeClickable(By.id("dateOfBirthInput")));

    	    // Clear using CTRL + A
    	    refreshedDob.sendKeys(Keys.CONTROL + "a");
    	    refreshedDob.sendKeys(Keys.DELETE);

    	    // Enter the DOB
    	    refreshedDob.sendKeys(dobValue);
    	    refreshedDob.sendKeys(Keys.ENTER); 
    }


    public void enterSubject(String subject){
        removeAds();
        WebElement sub = wait.until(ExpectedConditions.elementToBeClickable(subjectInput));
        sub.sendKeys(subject);
        sub.sendKeys(Keys.ENTER);
    }

    public void enterHobbies(String hobby){
        removeAds();

        switch (hobby.toLowerCase()) {
            case "sports":
                wait.until(ExpectedConditions.elementToBeClickable(hobbySports)).click();
                break;
            case "reading":
                wait.until(ExpectedConditions.elementToBeClickable(hobbyReading)).click();
                break;
            case "music":
                wait.until(ExpectedConditions.elementToBeClickable(hobbyMusic)).click();
                break;
        }
    }

    public void UploadPic(String path){
        removeAds();
        driver.findElement(uploadPic).sendKeys(path);
    }

    public void enterAddress(String address){
        removeAds();
        driver.findElement(currentAddress).sendKeys(address);
    }

    public void enterState(String value){
        removeAds();
        WebElement state = driver.findElement(stateInput);
        state.sendKeys(value);
        state.sendKeys(Keys.ENTER);
    }

    public void enterCity(String value){
        removeAds();
        WebElement city = driver.findElement(cityInput);
        city.sendKeys(value);
        city.sendKeys(Keys.ENTER);
    }

    public void clickSubmit(){
        removeAds();
        driver.findElement(submitBtn).click();
    }


   

        
    }
    
    



