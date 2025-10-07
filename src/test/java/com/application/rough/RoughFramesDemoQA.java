package com.application.rough;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RoughFramesDemoQA {

	public static void main(String[] args) {
//		Launch Chrome Browser
		WebDriver driver = new ChromeDriver();

//		Maximise the browser window
		driver.manage().window().maximize();

//		Launch the application
		driver.get("https://demoqa.com/frames");

//		Locate elements
		WebElement mainWindowElement = driver.findElement(By.xpath("//h1[@class='text-center']"));
		
//		Switch to frame from Main window
		driver.switchTo().frame("frame1");
		
		WebElement frameElement = driver.findElement(By.xpath("//h1[@id='sampleHeading']"));
		
//		Print frame element text
		System.out.println(frameElement.getText());
		
//		Switch back to main window
		driver.switchTo().defaultContent();
		
//		Print main window element text
		System.out.println(mainWindowElement.getText());

//		Close browser window
		driver.quit();

	}

}
