package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.Amazonpage;

public class Amazon extends BaseTest{
	
	@Test
	
	public void Amazon() throws InterruptedException {
		
		test = extent.createTest("amazon Test");
		log.info("login amazon");
		
		
		//pageobject class
		
		Amazonpage AMz = new Amazonpage(driver);
		
		//Keyword
		
		String Search = "mobile";
		
		 log.info(" first name");
		AMz.entersearchbox(Search);
	}

}
