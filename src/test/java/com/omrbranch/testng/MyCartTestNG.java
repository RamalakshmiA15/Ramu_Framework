package com.omrbranch.testng;

import org.testng.annotations.Test;

import com.omrbranch.page.MyCartPage;

public class MyCartTestNG {

	
	@Test(priority = -1)
	private void verifyAddAddress() {
		MyCartPage mycartPage = new MyCartPage();
		mycartPage.addAddress(2, "Rama", "Lakshmi", "512637563","No 3" , "EgambaranayakarStreet", "Tamil nadu", "Chennai", "600119");
		
	}
	
	@Test(priority = 0)
	private void verifyAddPayment() throws InterruptedException {
		MyCartPage mycartPage = new MyCartPage();
		mycartPage.addPayment("Debit Card", "555555555555552222", "March", 4, "1510");
	}
	
	
}
