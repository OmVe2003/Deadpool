package com.demowebshop.pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePomClass {
	
	WebDriver driver;
	public HomePomClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}

	@FindBy(linkText = "Register")
	private WebElement registerLink;
	
	@FindBy(linkText = "Log in")
	private WebElement loginLink;
	
	@FindBy(linkText = "Shopping cart")
	private WebElement cartLink;
	
	@FindBy(linkText = "Wishlist")
	private WebElement wishListLink;
	
	@FindBy(name = "q")
	private WebElement searchField;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchBtn;

	public WebElement getRegisterLink() {
		return registerLink;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getCartLink() {
		return cartLink;
	}

	public WebElement getWishListLink() {
		return wishListLink;
	}

	public WebElement getSearchField() {
		return searchField;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}
	


}
