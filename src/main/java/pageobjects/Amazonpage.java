package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Amazonpage {
	
	//Page Object class for your Amazon page
	
	WebDriver driver;
	
	//Declares a global driver variable.

	//This allows the driver to be used in every method of this page
	WebDriverWait wait;
	
	//Declares a global wait variable.

//You use this for explicit waits (e.g., waiting for an element to be clickable)
	
    public Amazonpage(WebDriver driver)
    //This is a constructor.
//It runs automatically when the page class object is created(Amazonpage page = new Amazonpage(driver);)
    {
  
    	
    	this.driver = driver;//Assigns the driver received from the test class to the page class driver.
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	//Explicitt tells Selenium:
    	//“Wait up to 10 seconds for any condition like visibility, clickability, etc
    }
    
    //locator
    
    By Search = By.id("twotabsearchtextbox");
    
    //field
    public void entersearchbox(String value) throws InterruptedException {
    	driver.findElement(Search).sendKeys(value);
    	JavascriptExecutor jse = (JavascriptExecutor)driver;
		
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		
		Thread.sleep(2000);
    }
}
