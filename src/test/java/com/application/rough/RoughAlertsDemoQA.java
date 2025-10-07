package com.application.rough;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;


public class RoughAlertsDemoQA {

	public static void main(String[] args) throws InterruptedException {
		
//		Launch chrome Browser
		WebDriver driver = new ChromeDriver();

//		Maximise the browser window
		driver.manage().window().maximize();

//		Delete all cookies
		driver.manage().deleteAllCookies();
		
//		Launch the application(https://demoqa.com/alerts)
		driver.get("https://demoqa.com/alerts");
		
//		Locate Alert buttons
		WebElement infoAlertButton = driver.findElement(By.xpath("//button[@id='alertButton']"));
		WebElement confirmationAlertButton = driver.findElement(By.xpath("//button[@id='confirmButton']"));
		WebElement promptAlertButton = driver.findElement(By.xpath("//button[@id='promtButton']"));
		
//		Launch Information alert
		infoAlertButton.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert = driver.switchTo().alert();
		
//		Print Alert message
		System.out.println(alert.getText());
		
		Thread.sleep(3000);
		
//		Click on OK button
		alert.accept();
		
//		Launch confirmation alert
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", confirmationAlertButton); // to scroll
		
		confirmationAlertButton.click();
		
		wait.until(ExpectedConditions.alertIsPresent());
		alert = driver.switchTo().alert();
		
//		Print Alert message
		System.out.println(alert.getText());
		
		Thread.sleep(3000);

//		Click on Cancel button
		alert.dismiss();
		
//		Launch prompt alert with dialog box alert
		promptAlertButton.click();
		wait.until(ExpectedConditions.alertIsPresent());
		
		alert = driver.switchTo().alert();
		
//		Print Alert message
		System.out.println(alert.getText());
		
		Thread.sleep(3000);
		
//		Click on OK button
		alert.accept();
		
//		Close browser window
		driver.quit();
		
	}

}
