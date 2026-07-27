package com.omrbranch.page;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.day5.utility.BaseClass;

public class MyCartPage extends BaseClass{
	public MyCartPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@data-target='#addressModal']")
	WebElement btnAddAddress;
	
	@FindBy(id = "address_type")
	WebElement txtAddressType;
	
	@FindBy(name = "first_name")
	WebElement txtFirstname;
	
	@FindBy(name = "last_name")
	WebElement txtLastName;
	
	@FindBy (name = "mobile")
	WebElement txtContact;
	
	@FindBy ( name = "apartment")
	WebElement txtHouseNo;
	
	@FindBy ( name = "address")
	WebElement txtAddress;
	
	
	@FindBy (xpath = "//select[@name='state']")
	WebElement ddnState;

	@FindBy (xpath = "//select[@name='city']")
	WebElement ddnCity;
	
	@FindBy ( name = "zipcode")
	WebElement txtZipCode;
	
	@FindBy ( xpath = "(//button[@type='submit'])[3]")
	WebElement btnSave;
	
	@FindBy(id  = "payment_type")
	WebElement ddnPayment;
	
	@FindBy(xpath = "//label[@for='visa_card']")
	WebElement rdoVisa;
	
	@FindBy(name = "card_no")
	WebElement txtCardNumber;
	
	@FindBy(id = "month")
	WebElement ddnMonth;
	
	@FindBy(id = "year")
	WebElement ddnYear;
	
	@FindBy(name = "cvv")
	WebElement txtCvv;
	
	@FindBy(id = "placeOrder")
	WebElement btnPlaceOrder;
	
	


	public WebElement getDdnPayment() {
		return ddnPayment;
	}

	public WebElement getRdoVisa() {
		return rdoVisa;
	}

	public WebElement getTxtCardNumber() {
		return txtCardNumber;
	}

	public WebElement getDdnMonth() {
		return ddnMonth;
	}

	public WebElement getDdnYear() {
		return ddnYear;
	}

	public WebElement getTxtCvv() {
		return txtCvv;
	}

	public WebElement getBtnPlaceOrder() {
		return btnPlaceOrder;
	}

	public WebElement getBtnAddAddress() {
		return btnAddAddress;
	}

	public WebElement getTxtAddressType() {
		return txtAddressType;
	}

	public WebElement getTxtFirstname() {
		return txtFirstname;
	}

	public WebElement getTxtLastName() {
		return txtLastName;
	}

	public WebElement getTxtContact() {
		return txtContact;
	}

	public WebElement getTxtHouseNo() {
		return txtHouseNo;
	}

	public WebElement getTxtAddress() {
		return txtAddress;
	}

	public WebElement getDdnState() {
		return ddnState;
	}

	public WebElement getDdnCity() {
		return ddnCity;
	}

	public WebElement getTxtZipCode() {
		return txtZipCode;
	}

	public WebElement getBtnSave() {
		return btnSave;
	}
	
	
	public void addAddress ( int addressType, String firstName, String lastName, String mobile, String apartment, String Address, String state, String city, String zipcode) {
		clickElement(btnAddAddress);
		selectOptionByIndex(txtAddressType, addressType);
		sendKeysElement(txtFirstname, firstName);
		sendKeysElement(txtLastName, lastName);
		sendKeysElement(txtContact, mobile);
		sendKeysElement(txtHouseNo, apartment);
		sendKeysElement(txtAddress, Address);
		selectOptionByText(ddnState, state);
		selectOptionByText(ddnCity, city);
		sendKeysElement(txtZipCode, zipcode);
		clickElement(btnSave);
		
		
		
	}
	
	public void addPayment(String paymentType, String cardNumber, String month, int year, String cvv ) throws InterruptedException {
		
		Thread.sleep(2000);
		selectOptionByValue(ddnPayment, paymentType);
		clickElement(rdoVisa);
		sendKeysElement(txtCardNumber, cardNumber);
		selectOptionByValue(ddnMonth, month);
		selectOptionByIndex(ddnYear, year);
		sendKeysElement(txtCvv, cvv);
		clickElement(btnPlaceOrder);
	}
	
	
	
	
	
	

	
	
}
