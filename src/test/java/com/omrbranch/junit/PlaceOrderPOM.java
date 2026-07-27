package com.omrbranch.junit;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

import com.omrbranch.day5.utility.BaseClass;
import com.omrbranch.page.LoginPage;
import com.omrbranch.page.MyCartPage;
import com.omrbranch.page.OrderConfirmationPage;
import com.omrbranch.page.ProductListingPage;
import com.omrbranch.page.ProductSearchPage;

import junit.framework.Assert;

public class PlaceOrderPOM extends BaseClass{
	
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
	@Ignore
	@Test
	public void createOrderId() throws IOException, InterruptedException {
		
		//Login
		LoginPage loginPage = new LoginPage();
		loginPage.login(getCellData("Data", 2, 0),getCellData("Data", 3, 0));
		
		ProductSearchPage productSearchPage = new ProductSearchPage();
		String loginSuccessMessage = productSearchPage.welcomeMessage();
		Assert.assertEquals("verify login", "Welcome Ramalakshmi", loginSuccessMessage);
		
		//ProductSearch
		productSearchPage.searchProduct(getCellData("Data",1,3));
		Assert.assertEquals("Verify search results", "Search Result - Nuts", productSearchPage.searchMessage());

		//Add product
		ProductListingPage productListingPage = new ProductListingPage();
		productListingPage.addProduct();
		productListingPage.gotoCart();
		
		//add Address
		MyCartPage myCartPage = new MyCartPage();
		myCartPage.addAddress(2,  getCellData("Data", 2, 3),  getCellData("Data", 3, 3),  getCellData("Data", 4, 3),  getCellData("Data", 5, 3),  getCellData("Data", 6, 3),  getCellData("Data", 7, 3),  getCellData("Data", 8, 3),  getCellData("Data", 9, 3));
		myCartPage.addPayment( getCellData("Data", 10, 3),  getCellData("Data", 11, 3),  getCellData("Data", 12, 3), 4,  getCellData("Data", 14, 3));
		closeAllWindow();
		
	}
	
	@Test
	public void verifyPlaceOrder () throws IOException {
		LoginPage loginPage = new LoginPage();
		loginPage.login(getCellData("Data", 2, 0),getCellData("Data", 3, 0));
		OrderConfirmationPage orderCOnfirmationPage = new OrderConfirmationPage();
		String orderId = orderCOnfirmationPage.printOrderId();
		System.out.println(orderId);
		Assert.assertEquals("verify orderId", "289119", orderId);
	}

	
	
}
