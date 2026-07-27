package com.omrbranch.testng;

import org.testng.annotations.Test;

import com.omrbranch.page.ProductListingPage;

public class ProductListingPageTestNG {
	
	@Test(priority = -2)
	private void verifyAddProduct() throws InterruptedException {
		ProductListingPage productListingPage = new ProductListingPage();
		productListingPage.addProduct();
		productListingPage.gotoCart();
	}
	

}
