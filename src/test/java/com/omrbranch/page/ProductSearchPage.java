package com.omrbranch.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.day5.utility.BaseClass;

public class ProductSearchPage extends BaseClass{
	public ProductSearchPage () {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@data-testid='username']")
	private WebElement txtwelcomemessage;
	
	@FindBy(id = "search")
	private WebElement txtSearchBox;
	
	@FindBy(xpath = "//h5[contains(text(),'Search Result')]")
	private WebElement txtSearchMessage;

	public WebElement getTxtSearchMessage() {
		return txtSearchMessage;
	}

	public WebElement getTxtwelcomemessage() {
		return txtwelcomemessage;
	}

	public WebElement getTxtSearchBox() {
		return txtSearchBox;
	}
	
	
	
	public String welcomeMessage() {
		String text = getTextElement(txtwelcomemessage);
		return text;
	}

	
	public void searchProduct(String keyword) {
		
		sendKeysElementEnter(txtSearchBox, keyword);
		
	}
	public String searchMessage() {
		
		return getTextElement(txtSearchMessage);
		
	}
	
	
}
