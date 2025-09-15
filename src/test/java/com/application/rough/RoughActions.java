package com.application.rough;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;

public class RoughActions {
	// WebElements
	// Buttons
	// Text box
	// Drop down
	// RadioButton
	// Check box
	// Images
	// Labels/Text
	// WebTables
	// Calendar

//Actions
	// isElementDisplayed
	// isElementEnabled
	// click
	// Enter Text
	// Select option
	// Scroll
	// Double click
	// Right click
	// DragAndDrop
	// MouseHover

	public static void main(String[] args) {

		// 1. Launch the browser
		WebDriver driver = new ChromeDriver();

		// 2. Maximise the browser window
		driver.manage().window().maximize();

		// 3. Enter URL and launch browser
		driver.get("");

		// 4. Locate the services element using relative locator
		WebElement element = driver.findElement(By.xpath(""));

		// 5. Whether element is displayed in the page
		boolean isElementAvailable = element.isDisplayed();

		// 6. Whether element is enabled in the page
		boolean isElementEnabled = element.isEnabled();

		/************* Hidden Elements ********************/
		// Scroll to hidden element
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);


		// Click on hidden element
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);


		// Enter text in hidden element
		((JavascriptExecutor) driver).executeScript("argument[0].value('Text to enter');",element);

		/************* Button Element ********************/

		// Check the label of the button
		String labelValue = element.getDomAttribute("value"); // when label is added as attribute value
		String labelText = element.getText(); // when label is added as text value

		// Click on the button
		element.click();

		/*************** Text Box ********************/

		// Clear the text box
		element.clear();

		// Enter text into text box
		element.sendKeys("Text to Enter");

		/************* Drop-Down Elements ********************/

		// Analyse all the options available in the drop down
		Select s = new Select(element);

		// Select one of the option from drop down
		s.selectByIndex(0);
		s.selectByValue("ws");
		s.selectByVisibleText("Web Service");

		// Verify selected option
		String selectedOption = s.getFirstSelectedOption().getText();

		// Verify total options
		s.getOptions();

		// When drop down is multi-select drop down
		s.selectByIndex(0);
		s.selectByValue("ws");
		s.selectByVisibleText("Web Service");
		s.deselectByIndex(0);
		s.deselectByValue("ws");
		s.deselectByVisibleText("web service");
		s.deselectAll();

		/************* CheckBox Elements ********************/

		// Verify whether checkbox is selected already
		// Click on the checkbox

		if (element.isSelected())
			element.click();

		/************* Radio Button Elements ********************/

		// Click on radio button element
		element.click();

		/************* Image Elements ********************/

		// Verify element is displayed
		element.isDisplayed();

		/************* Text/Label Elements ********************/

		// Check the label of the button
		element.getDomAttribute("value");
		element.getText();

		/************* Mouse And keyboard Actions ********************/

		Actions action = new Actions(driver);

		// Double click on the element
		action.doubleClick(element).perform();

		// Right click on element
		action.contextClick(element).perform();

		// Drag and Drop
		action.dragAndDrop(element, element);

		// Press multiple keys together
		action.keyDown(Keys.CONTROL).keyDown(Keys.DELETE).keyUp(Keys.DELETE).perform();

		/************* Selenium Waits ********************/
		
		//implicit wait ==> wait for next line and upcoming line of method for maximum time specified and also proceed further without waiting if next line
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//explicit wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(null, 0));
		
		//Fluent wait
		Wait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)).pollingEvery(Duration.ofSeconds(5));
		fluentWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(null, 0));
	}

}
