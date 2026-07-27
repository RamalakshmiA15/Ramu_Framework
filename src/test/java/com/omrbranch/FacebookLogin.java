package com.omrbranch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {
	public void loginToFaceBook() {
		
WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement txtEmail = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
		txtEmail.sendKeys("Ramalakshmi@gmail.com");
		WebElement txtPassword = driver.findElement(By.id("_R_1hmkqsqppb6amH1_"));
		txtPassword.sendKeys("password");
		
		WebElement btnLogin = driver.findElement(By.xpath("//span[text()='Log in']"));
		btnLogin.click();
	}

	
	public static void main(String[] args) {
		
		FacebookLogin login = new FacebookLogin();
		login.loginToFaceBook();
	}
}
