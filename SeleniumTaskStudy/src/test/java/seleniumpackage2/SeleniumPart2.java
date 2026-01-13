package seleniumpackage2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v142.deviceaccess.model.DeviceRequestPrompted;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumPart2 {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver-win64/chromedriver.exe");
		
		ChromeDriver driver=new ChromeDriver();
		
		
		//  1) Drag & Drop 
		
//		driver.get("https://demoqa.com/droppable");

		
//		WebElement source=driver.findElement(By.id("draggable"));
//		WebElement target=driver.findElement(By.id("droppable"));
//		
//		Actions actions=new Actions(driver);
//		actions.dragAndDrop(source, target).perform();
		
		
		/* If interviewer asks:

			dragAndDrop not working?

			Correct answer:

			Because of JS-heavy UI → need clickAndHold + moveToElement
			
		*/
		
//		actions.clickAndHold(source).moveToElement(target).release().perform();
		
		
		// 2)  Navigation
		
	
//		driver.get("https://www.amazon.in");
//		Thread.sleep(3000);
//		driver.navigate().to("https://google.com");
//		Thread.sleep(2000);
//		driver.navigate().back();
//		Thread.sleep(3000);
//		driver.navigate().forward();
//		Thread.sleep(3000);
//		driver.navigate().refresh();
		
		
		
		// 3) File Upload
		
//		driver.get("https://the-internet.herokuapp.com/upload");
//		
//		WebElement upload=driver.findElement(By.id("file-upload"));
//		upload.sendKeys("C:\\Users\\Dell\\Downloads");
//		driver.findElement(By.id("file-submit")).click();
//		
		
		// 4) Screenshot
		
//		driver.get("https://flipkart.com");
//		
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File src=ts.getScreenshotAs(OutputType.FILE);
//		File dest=new File("C:\\Users\\Dell\\Downloads\\newScreenshot.png");
//		
//		FileUtils.copyFile(src, dest);
		
		
	//	Realtime like for automation focused  works on any machines 
//		driver.get("https://zomato.com");
//		
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		
//		File src=ts.getScreenshotAs(OutputType.FILE);
//		
//		String path=System.getProperty("user.home")+"\\Downloads\\screenshot_"+System.currentTimeMillis()+".png";
//		
//		File dest = new File(path);
//		
//		FileUtils.copyFile(src, dest);
		
		
		// 5) Checkbox
		
//		driver.get("https://demoqa.com/automation-practice-form");
		
//		WebElement checkbox = driver.findElement(By.id("hobbies-checkbox-1"));
//		
//		if(!checkbox.isSelected()) {
//			checkbox.click();
//		}
		
		
		//  Note : - As Ads are  making the checkbox hidden so need to use  Scroll + JS click
        
		// Use JS Script executor -> (to solve the error : is not clickable at point (446, 676).)
		
//		WebElement checkbox = driver.findElement(By.id("hobbies-checkbox-1"));
//
//		((JavascriptExecutor) driver)
//		.executeScript("arguments[0].scrollIntoView(true);", checkbox);
//
//		((JavascriptExecutor) driver)
//		.executeScript("arguments[0].click();", checkbox);

		
       
		//  6)  Radio button
		
//		driver.get("https://demoqa.com/automation-practice-form");

//		WebElement maleRadio = driver.findElement(By.id("gender-radio-1"));
//
//		if (!maleRadio.isSelected()) {
//		    maleRadio.click();
//		}
		
		

		//  Note : - As Ads are  making the checkbox hidden so need to use  Scroll + JS click
        
		// Use JS Script executor -> (to solve the error : is not clickable at point (446, 676).)
		
//        driver.get("https://demoqa.com/automation-practice-form");
//
//        WebElement radiobutton = driver.findElement(By.id("gender-radio-1"));
//
//		((JavascriptExecutor) driver)
//		.executeScript("arguments[0].scrollIntoView(true);", radiobutton);
//
//		((JavascriptExecutor) driver)
//		.executeScript("arguments[0].click();", radiobutton);
//
// 
		 
		//  7) Submit button
		
//		driver.get("https://demoqa.com/automation-practice-form");
			 
//		driver.findElement(By.id("submit")).submit();
		
		// click ()
//		driver.findElement(By.id("submit")).click();
		
		// Tab key movement with enter
//		driver.findElement(By.id("firstName")).sendKeys("Arun",Keys.ENTER);

		
		//  8) Alerts 
		
         //Simple alert , Confirmation alert , prompt alert 
		 // methods(ways to handle)  ---> accept , dismiss , getText , sendKeys 
		
//		driver.get("https://demoqa.com/alerts");
//		driver.findElement(By.id("alertButton")).click();
//		Alert alert=driver.switchTo().alert();
//		System.out.println(alert.getText());
//		alert.accept();
		
		

//		driver.get("https://demoqa.com/alerts");
//
//		driver.findElement(By.id("confirmButton")).click();
//
//		Alert alert = driver.switchTo().alert();
//
//		System.out.println(alert.getText());
//		alert.accept();

		
//		
//		driver.get("https://demoqa.com/alerts");
//
//		driver.findElement(By.id("promtButton")).click();
//
//		Alert alert = driver.switchTo().alert();
//
//		alert.sendKeys("Freaky");
//		alert.accept();
//
//		
		
		
		   // 9)  JS Executor
		
//		   driver.get("https://demoqa.com/automation-practice-form");
		
		   // Scroll
		
//		   JavascriptExecutor js = (JavascriptExecutor) driver;
		   
		// Scroll down the page by 500 pixels

//	*	   js.executeScript("window.scrollBy(0, 500)");
//		   
//		   driver.findElement(By.id("userNumber")).sendKeys("9876543211");
		   
		// Scroll until element is visible
		   
//		   WebElement element=driver.findElement(By.id("subjectsInput"));
//
//	*	   js.executeScript("arguments[0].scrollIntoView(true);", element);
//
//		   element.sendKeys("Hello currently im testing for my studies");

		   // Click 
		   
	    // Click element using JS (WHEN NORMAL CLICK FAILS)
		   
//         WebElement element = driver.findElement(By.id("submit"));
//  *      js.executeScript("arguments[0].click();", element);
		   
		   
		// Enter value using JS (RARE BUT USED)
		   
//		   WebElement element = driver.findElement(By.id("firstName"));
//	*	   js.executeScript("arguments[0].value='Freaky';", element);
       
	   //  Get value/text using JS (ASSERTIONS)
		   
//		   WebElement element = driver.findElement(By.id("firstName"));
//		   element.sendKeys("Bharath");
//  *	   String value = (String) js.executeScript(
//		           "return arguments[0].value;", element);

//		   System.out.println(value);


	  //   Highlight element (DEBUGGING / DEMO)
//		   WebElement element = driver.findElement(By.id("firstName"));
//		   element.sendKeys("vmax");
//  *	   js.executeScript(
//				    "arguments[0].style.border='3px solid red';", element);

		   
	  //  String title = (String) js.executeScript("return document.title;");
//  *	  String url   = (String) js.executeScript("return document.URL;");
//
//		   System.out.println(url);


		
		
	 /*  10)   EXPLICIT WAIT 
	  * 
	  * | Condition                    | When to use       |
| ---------------------------- | ----------------- |
| visibilityOfElementLocated   | Element appears   |
| elementToBeClickable         | Button enabled    |
| presenceOfElementLocated     | DOM loaded        |
| textToBePresentInElement     | Status messages   |
| invisibilityOfElementLocated | Loader disappears |
| alertIsPresent               | JS alerts         |

	  */
		
//		driver.get("https://demoqa.com/automation-practice-form");
		
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
 /*		
		WebElement element = driver.findElement(By.id("dateOfBirthInput"));
 		wait.until(ExpectedConditions.visibilityOf(element)).sendKeys("10-11-1999");
 */
		
		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName"))).sendKeys("Ajay");
		
		
//		wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();
		
		
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//		
//		WebElement element = driver.findElement(By.id("status"));
//		
//		 wait.until(
//			    ExpectedConditions.textToBePresentInElement(
//			        element,"success"
//			    )
//			);
		
		
/*		wait.until(
			    ExpectedConditions.presenceOfElementLocated(
			        By.id("subjectsInput")
			    )
			);
*/
		
/*		driver.get("https://demoqa.com/alerts");
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.findElement(By.id("alertButton")).click();

		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println(alert.getText());
		alert.accept();
*/
		
		
		/* 11) CSS SELECTORS 
		 * 
		 * 1. ID selector
				driver.findElement(By.cssSelector("#username"));
		 * 
		 * 2. Class selector
				driver.findElement(By.cssSelector(".login-btn"));
		 * 
		 * 3. Tag selector
				By.cssSelector("input");
		 * 
		 * 4. ATTRIBUTE SELECTORS (MOST USED)
			->	Exact match
				By.cssSelector("input[name='username']")
		 * 
		 * -> Contains (*)
				By.cssSelector("input[name*='user']");
		 * 
		 * 
		 * -> Starts with (^)
				By.cssSelector("input[name^='user']");
		 * 
		 * 
		 * -> Ends with ($)
				By.cssSelector("input[name$='name']");
		 * 
		 * -> Tag + attribute
				By.cssSelector("input[type='password']");

		    ->Parent → child
				By.cssSelector("form#loginForm > input");


			-> direct child only

				Parent → descendant
				By.cssSelector("form#loginForm input");
		 * 
		 * 
		 * 
		 * 
		 */

		
		
		
		
	}

}
