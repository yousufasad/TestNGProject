package com.application.rough;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class RoughParabankActions {
	
	WebDriver driver = null;

	public static void main(String[] args) {
//		1. Launch browser window(Chrome)
		WebDriver driver = new ChromeDriver();
		
//		2. Maximise the browser window
		driver.manage().window().maximize();
		
//		3. Delete all the cookies
		driver.manage().deleteAllCookies();
		
//		4. Enter URL and Launch the application (https://parabank.parasoft.com/parabank/index.htm)
		driver.get("https://parabank.parasoft.com/parabank/index.htm"); // Wait unit page is going to load
		//driver.navigate("https://parabank.parasoft.com/parabank/index.htm"); // Don't wait 
		
//		5. Verify application title (ParaBank | Welcome | Online Banking)
		Assert.assertEquals(driver.getTitle(), "ParaBank | Welcome | Online Banking");
		
//		6. Verify application logo 
		WebElement logo = driver.findElement(By.xpath("//img[@class='logo']"));
		Assert.assertTrue(logo.isDisplayed());
		
//		7. Verify application caption (Experience the difference)
		WebElement caption = driver.findElement(By.xpath("//p[text()='Experience the difference']"));
		Assert.assertEquals(caption.getText(), "Experience the difference");
		
//		8. Enter Invalid credentials in User name and Password text boxes
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		username.clear(); // clear text
		username.sendKeys("Admin1"); //enter text in text box
		password.clear();
		password.sendKeys("Admin1234");
				
//		9. Verify button label (LOG IN) and Click on Login Button
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Log In']"));
		Assert.assertEquals(loginButton.getDomAttribute("value").toUpperCase(), "LOG IN");
		loginButton.isDisplayed();
		loginButton.isEnabled();
		loginButton.click();
				
//		10. Verify error message is coming
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//p[@class='caption']"),0));
		WebElement errorMessage = driver.findElement(By.xpath("//p[@class='error']"));
		//Assert.assertEquals(errorMessage.getText(), "The user name and password could not be verified.");		
		
//		11. Click on Admin page link
		WebElement adminPageLink = driver.findElement(By.xpath("//a[text()='Admin Page']"));
		adminPageLink.click();
		
//		12. Wait for Admin page
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//h1[contains(text(),'Administration')]"),0));
	
//		13. Select Data access mode as ' SOAP'	
		WebElement dataAccessMode = driver.findElement(dbaMode("soap"));
		dataAccessMode.click();
		
//		14. Scroll down till Loan provider
		WebElement loanProviderDropdown = driver.findElement(By.xpath("//select[@name='loanProvider']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", loanProviderDropdown);

			
//		15. Select Loan provider as 'Web Service'
		Select s = new Select(loanProviderDropdown);
		s.selectByVisibleText("Web Service");
		
//		16. Click on Submit button
		WebElement submitButton = driver.findElement(By.xpath("//input[ @value='Submit']"));
		submitButton.click();
				
//		17.wait for Successful submission message
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//b[text()='Settings saved successfully.']"), 0));
		
				
//		18.Click on Services Link
		WebElement serviceLink = driver.findElement(By.xpath("//ul[@class='leftmenu']/descendant::a[text()='Services']"));
		serviceLink.click();
				
//		19.Wait for Services page
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//span[text()='Available Bookstore SOAP services:']"), 0));

//		20.Scroll down till Bookstore services
		WebElement bookStoreServices = driver.findElement(By.xpath("//span[@class='heading' and text()='Bookstore services:']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", bookStoreServices);

//		21.Get total rows, columns in the bookstore service table
		List<WebElement> rows = driver.findElements(By.xpath("//span[text()='Bookstore services:']/following::table[1]/descendant::tr"));
		List<WebElement> columns = driver.findElements(By.xpath("//span[text()='Bookstore services:']/following::table[1]/descendant::tr[1]/child::td"));
		
		System.out.println("Total no: of rows "+rows.size());
		System.out.println("Total no: of columns "+columns.size());

//		22.Get Column headers of book store services table
		for(int i=0; i<columns.size(); i++)
		{
			System.out.println("Column Header "+(i+1)+" : "+columns.get(i).getText());

		}
				
//		23.Get all the data from book store service table
		for(int r=1; r<=rows.size(); r++)
		{
			for(int c=1; c<=columns.size(); c++)
			{
				WebElement cell = driver.findElement(getData(r, c));
				System.out.println("Row " +r+" Column "+c+ " Value is: "+cell.getText());
			}
		}
			
	
//		24.Close browser window
		driver.quit();
	}
	
	public static By dbaMode(String option)
	{
		return By.xpath("//input[@value='"+option+"']");
	}
	
	public static By getData(int row, int column)
	{
		return By.xpath("//span[text()='Bookstore services:']/following::table[1]/descendant::tr["+row+"]/child::td["+column+"]");
	
	}
}


//Practice test case:

//1. Launch browser window(Chrome)

//2. Maximize the browser window

//3. Delete all the cookies

//4. Enter URL and Launch the application (https://parabank.parasoft.com/parabank/index.htm)

//5. Verify application title (ParaBank | Welcome | Online Banking)

//6. Verify application logo 

//7. Verify application caption (Experience the difference)
		
//8. Enter Invalid credentials in Username and Password textboxes
		
//9. Verify button label (LOG IN) and Click on Login Button
		
//10. Verify error message is coming

//11. Click on Adminpage link

//12. Wait for admin page

//13. Select Data access mode as ' SOAP'

//14. Scrolldown till Loan provider
	
//15. Select Loanprovider as 'Web Service'
	
//16. Click on Submit button
		
//17.wait for Successful submission message
		
//18.Click on Services Link
		
//19.Wait for Services page

//20.Scrolldown till Bookstore services

//21.Get total rows, columns in the bookstore service table

//22.Get Column headers of book store services table
		
//23.Get all the data from book store service table

//24.Close browser window
