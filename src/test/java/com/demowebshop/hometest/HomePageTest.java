package com.demowebshop.hometest;


import java.time.Duration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demowebshop.pomtest.HomePomClass;
import com.demowebshop.utilitiestest.WebDriverUtilities;

public class HomePageTest {
	
	WebDriverUtilities wutil;
	HomePomClass hpc;
	

	@BeforeMethod
	public void start() {
		wutil = new WebDriverUtilities();
		wutil.initDriver("chrome");
		wutil.triggerUrl();
		wutil.maximize();	
		wutil.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		hpc = new HomePomClass(wutil.getDriver());
	}
	
	@Test
	public void navigateToRegisterLink() {
		hpc.getRegisterLink().click();
	}
	
	
	@AfterMethod
	public void end() {
		wutil.quitDriver();
	}
	
}
