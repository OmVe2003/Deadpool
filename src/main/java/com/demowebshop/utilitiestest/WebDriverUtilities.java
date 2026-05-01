package com.demowebshop.utilitiestest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverUtilities {
	
  WebDriver driver;
  
  // Only creates driver
  public void initDriver(String browser) {
      if (browser.equalsIgnoreCase("chrome")) {
          driver = new ChromeDriver();
      } else if (browser.equalsIgnoreCase("edge")) {
          driver = new EdgeDriver();
      } else {
          driver = new FirefoxDriver();
      }
  }

  // Only returns existing driver
  public WebDriver getDriver() {
      return driver;
  }
	
	public void triggerUrl() {
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public void maximize() {
		driver.manage().window().maximize();
	}
	
	public void quitDriver() {
		driver.quit();
	}

}
