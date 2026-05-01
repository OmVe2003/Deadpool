package com.demowebshop.pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPomClass {
	
	WebDriver driver;
	
	public RegisterPomClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText = "Register")
	private WebElement regBtn;

	@FindBy(id="gender-male")
	private WebElement malebtn;
	
	@FindBy(id="FirstName")
	private WebElement firstName;

	@FindBy(id="LastName")
	private WebElement lastName;
	
	@FindBy(id="Email")
	private WebElement emailLInk;
	
	@FindBy(id="Password")
	private WebElement passLink;
	
	@FindBy(id="ConfirmPassword")
    private	WebElement conforLink;
	
	@FindBy(id="register-button")
	private WebElement registerLink;

	
	public WebElement getRegBtn() {
		return regBtn;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getMalebtn() {
		return malebtn;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmailLInk() {
		return emailLInk;
	}

	public WebElement getPassLink() {
		return passLink;
	}

	public WebElement getConforLink() {
		return conforLink;
	}

	public WebElement getRegisterLink() {
		return registerLink;
	}

	
}

	
	

