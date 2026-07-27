package com.omrbranch.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.day5.utility.BaseClass;

public class LoginPage extends BaseClass {
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "email")
	private WebElement txtEmailId;
	
	@FindBy(id = "pass")
	private WebElement txtPassword;
	
	@FindBy(xpath = "//button[@value = 'login']")
	private WebElement btnLogin;

	public WebElement getTxtEmailId() {
		return txtEmailId;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}
	
	public WebElement getBtnLogin() {
		return btnLogin;
	}
	
	public void login(String mailId, String password) {
		sendKeysElement(txtEmailId, mailId);
		sendKeysElement(txtPassword, password);
		clickElement(btnLogin);
		
	}

	
	
	
	
	

}
