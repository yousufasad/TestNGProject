package com.application.rough;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RoughMouseActionsDemoQA {

	public static void main(String[] args) throws InterruptedException {
//		Launch browser window (Chrome)
		WebDriver driver = new ChromeDriver();
		
//		Maximize the browser window
		driver.manage().window().maximize();
		
//		Delete all the cookies
		driver.manage().deleteAllCookies();
	
//		Enter URL and Launch the application (https://demoqa.com/buttons)
		driver.get("https://demoqa.com/buttons");
		
//		Collect button elements
		WebElement doubleClickButton = driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		WebElement rightClickButton = driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
		WebElement clickMeButton = driver.findElement(By.xpath("//button[text()='Click Me']"));		
		
//		Initiate action class
		Actions action = new Actions(driver);
		
//		Perform double click action
		action.doubleClick(doubleClickButton).perform();
		
//		Perform Right Click Action
		action.contextClick(rightClickButton).perform();
		
//		Perform Mouse hover action on 'click me' button
		action.moveToElement(clickMeButton).perform();
		
//		hover and click
		action.moveToElement(clickMeButton).click().perform();

		Thread.sleep(5000);
	
//		Navigate to drag and drop elements page (https://demoqa.com/droppable)
		driver.navigate().to("https://demoqa.com/droppable");
		
//		Perform drag and drop action
		WebElement source = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement target = driver.findElement(By.xpath("//div[@id='droppable']"));
		action.dragAndDrop(source, target).perform();
	
//		Navigate to google page (https://www.google.co.in/)
		driver.navigate().to("https://www.youtube.com/");		

//		Search for information related to selenium and press enter button
		WebElement searchBox = driver.findElement(By.xpath("//input[@name='search_query']"));
		action.sendKeys(searchBox,"Selenium"+Keys.ENTER).perform(); //action class used in selenium for search
	
		Thread.sleep(3000);
		
//		Select all search results and paste it in the search box (Keyboard actions)
//		action.keyDown(Keys.CONTROL).sendKeys("a").perform(); // Used in Windows/Linux
		action.keyDown(Keys.COMMAND).sendKeys("a").perform(); // Used in macOS

//		action.keyDown(Keys.CONTROL).sendKeys("c").perform(); // Used in Windows/Linux
		action.keyDown(Keys.COMMAND).sendKeys("c").perform(); // Used in macOS
		
		WebElement searchResultBox = driver.findElement(By.xpath("//input[@name='search_query']"));
		action.click(searchResultBox).perform(); //action class used in for click action
	
//		action.keyDown(Keys.CONTROL).sendKeys("v").perform(); // Used in Windows/Linux
		action.keyDown(Keys.COMMAND).sendKeys("v").perform();
		Thread.sleep(5000);

//		Close browser window
		driver.quit();
		
	}

}
