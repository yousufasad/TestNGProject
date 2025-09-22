package com.application.rough;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RoughActionsDemoQA {
	
	static WebDriver driver=null;

	public static void main(String[] args) throws InterruptedException, AWTException {

//		1.Launch browser window
		 driver = new ChromeDriver();

// 		2.Maximise window
		driver.manage().window().maximize();

//		3.Delete all cookies
		driver.manage().deleteAllCookies();

//		4. Enter url
		driver.get("https://demoqa.com/automation-practice-form"); // get() will wait till all the elements get loaded

//		5. Wait for page to load
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

//		6. Enter First name and Last name
		WebElement fName = driver.findElement(By.xpath("//input[@id='firstName']"));
		//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", fName);

		fName.sendKeys("yousuf");

		WebElement lName = driver.findElement(By.xpath("//input[@id='lastName']"));
		lName.sendKeys("CM");

//		6. Enter email
		WebElement email = driver.findElement(By.xpath("//input[@id='userEmail']"));
		email.sendKeys("yousuf@mailinator.com");

//		6. Select gender(Male)
		WebElement gender = driver.findElement(selectGender("Female"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", gender);
		gender.click();

//		7. Enter the mobile no: using Java script executor	
		WebElement mobileNumber = driver.findElement(By.xpath("//input[@id='userNumber']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", mobileNumber); // to scroll
		((JavascriptExecutor)driver).executeScript("arguments[0].value='9898989898'", mobileNumber); // to enter mobile no:
			
// 		10.Select DOB (14-Feb-1991)
		WebElement dob= driver.findElement(By.xpath("//input[@id='dateOfBirthInput']"));
		dob.click();
		selectDOB("October", "1994","28");
		
//		11. Search and Select Computer Science
		WebElement subject = driver.findElement(By.xpath("//div[contains(@class, 'subjects') and contains(@class, 'value') ]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView()", subject);

		Actions action = new Actions(driver);
		action.sendKeys(subject, "Computer Science").perform();

		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	//	wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(subject.findElement(By.xpath("./option[text()='Computer Science']")),0));
		Thread.sleep(2000);

		WebElement option = driver.findElement(By.xpath("//div[text()='Computer Science' and contains(@class, 'option')]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click()",option);
		
//		12. Select hobbies as sports are reading
		WebElement hobbies = driver.findElement(hobbies("Sports"));
		if(!hobbies.isSelected())
			hobbies.click();
		
//		13. Upload photo
		WebElement uploadPhoto = driver.findElement(By.xpath("//label[@for='uploadPicture']"));
		uploadPhoto.click();
			
//		14. Wait till window open to upload the file
		Thread.sleep(5000);
		
//		15. Upload file
		String filePath = "//Users//yousuf//Downloads//upload.png";
		
		Robot robo = new Robot();
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(filePath), null); // copy to text into clip board
		
		//press cntrl+V key
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		
		//release cntrl+V key
		robo.keyRelease(KeyEvent.VK_CONTROL);
		robo.keyRelease(KeyEvent.VK_V);
		
		//press enter
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);

//		16. Upload file
		Thread.sleep(5000);
		
		// 17. Submit Details
		WebElement submitButton = driver.findElement(By.xpath("//button[@id='submit']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click()", submitButton);
		
// 		18. Close browser window
		driver.quit();
		
	}

	public static By selectGender(String option) {
		return By.xpath("//label[text()='"+option+"']");

	}
	
	public static By subject(String option)
	{
		return By.xpath("//div[text()='"+option+"']");
	}
	
	public static By hobbies(String option)
	{
		return By.xpath("//label[text()='"+option+"']");
	}
	
	public static void selectDOB(String Month, String Year, String Date) {
	    //Wait for calendar
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//select[contains(@class, 'month')]"), 0));
		
		//Locate month element
		WebElement month = driver.findElement(By.xpath("//select[contains(@class, 'month')]"));
		//Select month
		Select selectMonth = new Select(month);
		selectMonth.selectByVisibleText(Month);

		//Locate year element
		WebElement year = driver.findElement(By.xpath("//select[contains(@class, 'year')]"));
		//Select month
		Select selectYear = new Select(year);
		selectYear.selectByVisibleText(Year);

		//Locate Date Element
		WebElement date = driver.findElement(By.xpath("//div[text()="+Date+" and contains(@aria-label, \""+Month+"\")]"));
		//Select the date
		date.click();
		
	}
}
