package com.omrbranch.testng;

import org.testng.annotations.Test;

import com.omrbranch.page.OrderConfirmationPage;

public class OrderConfirmationPageTestNG {
	
	@Test(enabled = false)
	private void verifyOrderNO() {
		OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage();
		orderConfirmationPage.printOrderId();
	}

}
