package com.omrbranch.day4;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PlaceOrder {
	
	public void placeOrderForNuts() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		
		//Login
		login(driver);
		Thread.sleep(2000);
		WebElement txtWelcome = driver.findElement(By.xpath("//a[@class='icoTwitter mr-2 dropdown-toggle']"));
		System.out.println("Successfully logged in. The page says "+txtWelcome.getText());
		
		//Search the product Nut
		Thread.sleep(2000);
		WebElement txtSearch = driver.findElement(By.id("search"));
		
		txtSearch.sendKeys("Nuts");
		WebElement btnSearchProduct = driver.findElement(By.xpath("//button[@data-testid='searchbtn']"));
		btnSearchProduct.click();
		Thread.sleep(2000);
		WebElement txtSearchPrint = driver.findElement(By.xpath("//h5[contains(text(),'Search Result')]"));
		System.out.println("product search result shows " + txtSearchPrint.getText());
		
		
		//Add product to cart
		WebElement btnAddProduct = driver.findElement(By.xpath("(//a[text()='Add'])[1]"));
		btnAddProduct.click();
		Thread.sleep(2000);
		WebElement btnAddVariant = driver.findElement(By.id("cart-24"));
		btnAddVariant.click();
		Thread.sleep(2000);
		WebElement btnGotoCart = driver.findElement(By.xpath("//a[text()=' Go To Cart ']"));
		btnGotoCart.click();
		
		//Add delivery address
		WebElement btnAddAddress = driver.findElement(By.xpath("//div[@data-target='#addressModal']"));
		btnAddAddress.click();
		WebElement ddnAddressType = driver.findElement(By.id("address_type"));
		Select dropdown = new Select
				(ddnAddressType);
		dropdown.selectByIndex(2);
		WebElement txtFirstName = driver.findElement(By.name("first_name"));
		txtFirstName.sendKeys("Rama");
		WebElement txtLastName = driver.findElement(By.name("last_name"));
		txtLastName.sendKeys("Lakshmi");
		WebElement txtContact = driver.findElement(By.name("mobile"));
		txtContact.sendKeys("7397380425");
		WebElement txtHouseNo = driver.findElement(By.name("apartment"));
		txtHouseNo.sendKeys("No3");
		WebElement txtAddress = driver.findElement(By.name("address"));
		txtAddress.sendKeys("Egambaranayakar Street, shollinganallur");
		WebElement ddnState = driver.findElement(By.xpath("//select[@name='state']"));
		Select dropDownState = new Select(ddnState);
		dropDownState.selectByVisibleText("Tamil Nadu");
		WebElement ddnCity = driver.findElement(By.xpath("//select[@name='city']"));
		Select dropDownCity = new Select(ddnCity);
		dropDownCity.selectByVisibleText("Chennai");
		WebElement txtZipCode = driver.findElement(By.name("zipcode"));
		txtZipCode.sendKeys("600119");
		WebElement btnSave = driver.findElement(By.xpath("(//button[@type='submit'])[3]"));
		btnSave.click();
		Thread.sleep(2000);
		
		
		//Add payment method
		
		WebElement ddnPayment = driver.findElement(By.id("payment_type"));
		Select dropdownPayment = new Select(ddnPayment);
		dropdownPayment.selectByValue("debit_card");
		WebElement rdoVisa = driver.findElement(By.xpath("//label[@for='visa_card']"));
		rdoVisa.click();
		
		WebElement txtCardNumber = driver.findElement(By.name("card_no"));
		txtCardNumber.sendKeys("5555555555552222");
		WebElement ddnMonth = driver.findElement(By.id("month"));
		Select dropDownMonth = new Select(ddnMonth);
		dropDownMonth.selectByValue("March");
		
		WebElement ddnYear = driver.findElement(By.id("year"));
		Select dropDownYear = new Select(ddnYear);
		dropDownYear.selectByIndex(4);
		WebElement txtCvv = driver.findElement(By.name("cvv"));
		txtCvv.sendKeys("1510");
		WebElement btnPlaceOrder = driver.findElement(By.id("placeOrder"));
		btnPlaceOrder.click();
		Thread.sleep(2000);
		
		driver.close();
		WebDriver driver1 = new ChromeDriver();
		driver1.manage().window().maximize();
		driver1.get("https://www.omrbranch.com/");
		//Again login
		login(driver1);
		Thread.sleep(2000);
		WebElement btnWelcome = driver1.findElement(By.xpath("//a[contains(text(),'Welcome ')]"));
		btnWelcome.click();
		WebElement btnMyAccount = driver1.findElement(By.xpath("//a[text()='My Account']"));
		btnMyAccount.click();
		WebElement btnOrders = driver1.findElement(By.xpath("//a[text()='orders']"));
		btnOrders.click();
		Thread.sleep(2000);
		WebElement txtOrderNo = driver1.findElement(By.xpath("(//span[@class='font16 ml-2'])[1]"));
		System.out.println("OrderId is "+txtOrderNo.getText());
		
		
		
		
		
		
	}
	
	public void login(WebDriver driver) {
		
		WebElement txtEmail = driver.findElement(By.id("email"));
		txtEmail.sendKeys("lakshmibharathi15@gmail.com");
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Ramu15@greens");
		WebElement btnLogin = driver.findElement(By.xpath("//button[text()='Login']"));
		btnLogin.click();
	}
	

	
	public static void main(String[] args) throws InterruptedException {
		PlaceOrder placeOrder = new PlaceOrder();
		placeOrder.placeOrderForNuts();
	}
}
