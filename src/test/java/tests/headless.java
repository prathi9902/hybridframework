package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class headless {
	
	 @Test
	    public void headlessTest() {
		 
		 ChromeOptions options = new ChromeOptions(); 
		 
		 options.addArguments("--headless=new"); 
		 
		 WebDriver driver = new ChromeDriver(options);
		 
		 System.out.println("Applanuch");
		 

}
	
}
