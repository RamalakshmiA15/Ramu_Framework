package com.omrbranch.junit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class JunitSample {

	
	static WebDriver driver;
	@AfterClass
	public static void afterClass() {
		driver.quit();
	}
	@BeforeClass
	public static void beforeClass() {
		driver  = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Before
	public void beforeMethod() throws IOException{
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("C:\\Users\\91887\\Desktop\\Ramu\\java preparation\\classes\\FrameworkTask\\sample.png"));
		
		
	}
	
	@Test
	public void login() {
		WebElement txtUser = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
		txtUser.sendKeys("Ramalakshmi@gmail.com");
		WebElement txtPassword = driver.findElement(By.id("_R_1hmkqsqppb6amH1_"));
		txtPassword.sendKeys("12345678");
		WebElement btnLogin = driver.findElement(By.xpath("//span[text()='Log in']"));
		btnLogin.click();
	}
	@After
	public void afterMethod() throws IOException{
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("C:\\Users\\91887\\Desktop\\Ramu\\java preparation\\classes\\FrameworkTask\\after.png"));
		
		
	}
	
}
