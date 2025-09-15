package com.application.rough;
import static org.testng.Assert.assertEquals;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;


public class RoughAssertions {
	// Verification ==> Conditional Statements

			// Validation ==> Assertions

			// 1. To Compare ==> Assert.assertEquals & Assert.assertNotEqual
			// 2. To Check Condition ==> Assert.assertTrue & Assert.assertFalse
			// 3. To Perform null check ==> Assesrt.assertNull & Assert.assertNotNull
			// 4. To Fail the script ==> Assert.fail();

	public static void main(String[] args) {
		//Created object of soft assert
		SoftAssert softassert = new SoftAssert();

		// 1. Launch the Browser window (Browser = Chrome)
		WebDriver driver = new ChromeDriver();

		// 2. Maximise to specific resolution(800x400)
		//driver.manage().window().setSize(new Dimension(800, 400));
		 
		// 3. Maximise the browser window
		driver.manage().window().maximize();

		// 4. Delete all browser cookies
		driver.manage().deleteAllCookies();

		// 5. Enter URL and Launch the Application (https://www.google.co.in/)
		driver.get("https://www.google.co.in/"); // will wait until all page elements are going to load

		// 6. Verify the application title (Google)
		String title = driver.getTitle();
		
		//Assert.assertEquals(driver.getTitle(), "Yahoo");
		softassert.assertEquals(driver.getTitle(), "Yahoo");

		// 7. Navigate to Different application (https://www.selenium.dev/)
		driver.navigate().to("https://www.selenium.dev/"); // won't wait for page load
		softassert.assertEquals(driver.getTitle(),"Java");
		
		softassert.fail("I want to fail");
		
		// 8. Close the browser
		driver.quit();
		
		softassert.assertAll();
	}
}
