package com.omrbranch.testng;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.omrbranch.day5.utility.BaseClass;
import com.omrbranch.page.LoginPage;
import com.omrbranch.page.MyCartPage;
import com.omrbranch.page.OrderConfirmationPage;
import com.omrbranch.page.ProductListingPage;
import com.omrbranch.page.ProductSearchPage;

public class ExecuteTestNG extends BaseClass{
	
	@BeforeClass
	public  void beforeClass() throws IOException {
		browserLaunch();
		enterApplicationUrl("https://www.omrbranch.com/");
		maximizeWindow();
		implicitWait();

	}
	
	/*@AfterClass()
	public void closeDriver()
	{
		closeAllWindow();
	}*/
	
	@BeforeMethod()
	public void beforeScreenshot() throws IOException
	{
	 screenshot(new File("C:\\Users\\91887\\Desktop\\Ramu\\java preparation\\classes\\FrameworkTask"+System.currentTimeMillis()+"before.png"));
	}
	@AfterMethod()
	public void afterScreenshot() throws IOException
	{
	 screenshot(new File("C:\\Users\\91887\\Desktop\\Ramu\\java preparation\\classes\\FrameworkTask"+System.currentTimeMillis()+"after.png"));
	}
	
	@Test(priority = -5)
	private void verifyLogin() {
		
		LoginPage loginPage = new LoginPage();
		loginPage.login("lakshmiBHarathi15@gmail.com", "Ramu15@greens");
		
	}
	@Test(priority = -4)
	private void verifyWelcomeMessage() {
		ProductSearchPage productSearchPage = new ProductSearchPage();
	    String text = productSearchPage.welcomeMessage();
	    
	
	}
	
	
	
	@Test(priority = -3)
	private void verifySearchProduct() {
		ProductSearchPage productSearchPage = new ProductSearchPage();
		productSearchPage.searchProduct("Nuts");
		String verifyText = productSearchPage.searchMessage();
		
	}
	
	@Test(priority = -2)
	private void verifyAddProduct() throws InterruptedException {
		ProductListingPage productListingPage = new ProductListingPage();
		productListingPage.addProduct();
		productListingPage.gotoCart();
	}
	@Test(priority = -1)
	private void verifyAddAddress() {
		MyCartPage mycartPage = new MyCartPage();
		mycartPage.addAddress(2, "Rama", "Lakshmi", "5126375632","No 3" , "EgambaranayakarStreet", "Tamil Nadu", "Chennai", "600119");
		
	}
	
	@Test(priority = 0)
	private void verifyAddPayment() throws InterruptedException {
		MyCartPage mycartPage = new MyCartPage();
		mycartPage.addPayment("debit_card", "5555555555552222", "March", 2, "1510");
	}
	@Test
	private void verifyOrderNO() {
		LoginPage loginPage = new LoginPage();
		loginPage.login("lakshmiBHarathi15@gmail.com", "Ramu15@greens");
		OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage();
		orderConfirmationPage.printOrderId();
	}
	
	

}
