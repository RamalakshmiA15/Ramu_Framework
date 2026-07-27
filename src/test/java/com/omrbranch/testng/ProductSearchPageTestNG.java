package com.omrbranch.testng;

import org.testng.annotations.Test;

import com.omrbranch.page.ProductSearchPage;

public class ProductSearchPageTestNG {

	
	@Test(priority = -4)
	private void verifyWelcomeMessage() throws InterruptedException {
		ProductSearchPage productSearchPage = new ProductSearchPage();
	    String text = productSearchPage.welcomeMessage();
	    
	
	}
	
	
	
	@Test(priority = -3)
	private void verifySearchProduct() {
		ProductSearchPage productSearchPage = new ProductSearchPage();
		productSearchPage.searchProduct("Nuts");
		String verifyText = productSearchPage.searchMessage();
		
	}
	
	
}
