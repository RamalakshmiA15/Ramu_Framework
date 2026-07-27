package com.omrbranch.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.day5.utility.BaseClass;

public class ProductListingPage extends BaseClass {
	public ProductListingPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//a[text()='Add'])[1]")
	WebElement btnAdd;
	
	@FindBy(id = "cart-24")
	WebElement btnAddVariant;
	
	@FindBy(xpath = "//a[text()=' Go To Cart ']")
	WebElement btngotoCart;

	public WebElement getBtnAdd() {
		return btnAdd;
	}

	public WebElement getBtnAddVariant() {
		return btnAddVariant;
	}
	
	public void addProduct() throws InterruptedException {
		clickElement(btnAdd);
		clickElement(btnAddVariant);
		Thread.sleep(2000);
	}
	
	public void gotoCart () {
		clickElement(btngotoCart);
	}
	
	
	

}
