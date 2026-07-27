package com.omrbranch.junit;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;

import com.omrbranch.day5.utility.BaseClass;

public class PlaceOrderJunit extends BaseClass{
	
	@BeforeClass
	public static void beforeClass() throws IOException {
		browserLaunch();
		enterApplicationUrl(getCellData("Data",1,0));
		maximizeWindow();
		implicitWait();

	}

	@AfterClass
	public static void afterClass() {

	//	closeAllWindow();
	}
	
	@Test
	public void createOrderId() throws IOException, InterruptedException {

		WebElement txtEmailId = findLocatorById("email");
		sendKeysElement(txtEmailId, getCellData("Data", 2, 0));

		WebElement txtPassword = findLocatorById("pass");
		sendKeysElement(txtPassword, getCellData("Data",3 , 0));

		WebElement btnLogin = findLocatorByXpath("//button[@value='login']");
		clickElement(btnLogin);

		WebElement textLoginMessage = findLocatorByXpath("//a[@data-testid='username']");
		String actLoginMessage = getTextElement(textLoginMessage);
		Assert.assertEquals("Verify after login", "Welcome Ramalakshmi", actLoginMessage);
		
		
		//search nuts
		
		WebElement txtSearch = findLocatorById(getCellData("Data",2,2));
		sendKeysElement(txtSearch,getCellData("Data",1,3));
		WebElement btnSearchProduct = findLocatorByXpath(getCellData("Data",3,2));
		clickElement(btnSearchProduct);
		WebElement txtsearchResult = findLocatorByXpath("//h5[contains(text(),'Search Result')]");
		Assert.assertEquals("Verify search results", "Search Result - Nuts", getTextElement(txtsearchResult));

		
		//add to cart
		WebElement btnAddProduct = findLocatorByXpath(getCellData("Data", 4, 2));
		clickElement(btnAddProduct);
		WebElement btnAddVariant = findLocatorById(getCellData("Data",5,2));
		clickElement(btnAddVariant);
		Thread.sleep(2000);
		WebElement btnGotoCart = findLocatorByXpath(getCellData("Data",6,2));
		clickElement(btnGotoCart);
		WebElement txtProductName = findLocatorByXpath("//a[contains(text(), 'Happilo ')]");
		Assert.assertNotEquals("Verify product ",getCellData("Data",16,3) , getTextElement(txtProductName));
		
		
		//
		
		WebElement ddnPayment = findLocatorById(getCellData("Data", 18, 2));
		selectOptionByValue(ddnPayment, getCellData("Data", 10, 3));
		WebElement rdoVisa  = findLocatorByXpath(getCellData("Data", 19, 2));
		clickElement(rdoVisa);
		WebElement txtCardNumber = findLocatorByName(getCellData("Data", 20, 2));
		sendKeysElement(txtCardNumber, getCellData("Data", 11, 3));
		WebElement ddnMonth = findLocatorById(getCellData("Data", 21, 2));
		selectOptionByValue(ddnMonth, getCellData("Data", 12, 3));
		WebElement ddnYear = findLocatorById(getCellData("Data", 22, 2));
		//doubt
		selectOptionByIndex(ddnYear,4 );
		WebElement txtCvv = findLocatorByName(getCellData("Data", 23, 2));
		sendKeysElement(txtCvv, getCellData("Data", 14, 3));
		WebElement btnPlaceOrder = findLocatorById(getCellData("Data", 24, 2));
		
		clickElement(btnPlaceOrder);
		closeAllWindow();
		
	
	}
	
	
	
	

}
