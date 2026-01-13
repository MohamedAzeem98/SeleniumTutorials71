package seleniumpackage2;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Seleniumpart1 {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		
		// Login Actions ---> orangehrm (TextBox)
		
//		driver.get("https://www.google.com");
//		System.out.println("Welcome"+driver.getTitle());
//		driver.findElement(By.xpath("//*[@name='q']")).sendKeys("ChatGPT");
//		driver.findElement(By.xpath("(//input[@value='Google Search'])[2]")).click();
//		driver.findElement(By.xpath("//a[contains(text(),'Gmail')]")).click();
		
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		driver.manage().window().maximize();
//		Thread.sleep(3000);
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//		
//		
		
		//button movement --> Tools QA
		
		// 1) Right click
		
//		driver.get("https://demoqa.com/buttons");
//		WebElement rightClick=driver.findElement(By.id("rightClickBtn"));
//		
//		Actions rightClickbutton=new Actions(driver);
//		rightClickbutton.contextClick(rightClick).perform();
//		
		
		// 2) Double click
		
//		driver.get("https://demoqa.com/buttons");
//		WebElement doubleClickBtn=driver.findElement(By.id("doubleClickBtn"));
//		
//		Actions doubleClickBtnAction=new Actions(driver);
//		doubleClickBtnAction.doubleClick(doubleClickBtn).perform();
//		
		// 3) Mouse Hover Over Element
		
//		driver.get("https://demoqa.com/menu");
//		
//		WebElement hover1=driver.findElement(By.linkText("Main Item 2"));
//		
//		Actions hoveraction1=new Actions(driver);
//		hoveraction1.moveToElement(hover1).perform();
//		
		// 4) Mouse Hover -- inspect the inner element 
		  // Sources- -> EvenListenersbreakpoint ---> Mouse ---> click
		
//		WebElement hover2=driver.findElement(By.linkText("Sub Item"));
		
		// 5) Mouse Hover ---> click
		
//		hover2.click();
		
		
		// 6) Find position/location of button  
		
//		driver.get("https://demoqa.com/buttons");
//		
//		Thread.sleep(3000);
//		
//		int locationX = driver.findElement(By.id("doubleClickBtn")).getLocation().getX();
//		int locationY = driver.findElement(By.id("doubleClickBtn")).getLocation().getY();
//		
//		System.out.println("Location X : "+locationX);
//		System.out.println("Location Y : "+locationY);
		
		// 6) Find Size of button
		
//		int btn_Height=driver.findElement(By.id("doubleClickBtn")).getSize().getHeight();
//		int btn_Width=driver.findElement(By.id("doubleClickBtn")).getSize().getWidth();
//		
//		System.out.println("Height : "+btn_Height);
//		System.out.println("Width : "+btn_Width);
		
		
		// 7) Find the position of button using rect method
		
//		driver.get("https://demoqa.com/buttons");
//		Thread.sleep(3000);
//		
//		WebElement xposition= driver.findElement(By.id("doubleClickBtn"));
//		
//		WebElement yposition=driver.findElement(By.id("doubleClickBtn"));
//		
//		System.out.println("X position using rect method : "+xposition.getRect().getX());
//		System.out.println("Y position using rect method : "+yposition.getRect().getY());
//		
	
		// 7) Find the Size of button using rect method
		
//		System.out.println("Height using Rect method : "+xposition.getRect().getHeight());
//		System.out.println("Width using Rect method : "+yposition.getRect().getWidth());
//	

	    // 8) Find & get CSS props - text color , background color , border color
		
//		driver.get("https://demoqa.com/buttons");
//		Thread.sleep(3000);
//		
//		WebElement textcolor=driver.findElement(By.id("doubleClickBtn"));
//		String color= textcolor.getCssValue("color");
//		System.out.println(" The text color is : "+color);
//		
//		WebElement backgroundcolor=driver.findElement(By.id("doubleClickBtn"));
//		System.out.println("The Background color is : "+backgroundcolor.getCssValue("background-color"));
//		
//		WebElement bordercolor=driver.findElement(By.id("doubleClickBtn"));
//		System.out.println("The Border color is : "+bordercolor.getCssValue("border-color"));
//	
//	
	
		// 9) Find button is enabled or disabled (website : Internet-herokuapp.com)
		
//		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
//		Thread.sleep(3000);
//		
//		WebElement button=driver.findElement(By.xpath("//input[@type='text']"));
//		boolean buttonValue=button.isEnabled();
//		
//		System.out.println("Is Button is Enabled ? : "+buttonValue);
		
		
		// solution for issue IsEnabled method always return true
		
//		WebElement button1=driver.findElement(By.xpath("//input[@type='text']"));
//
//		String buttonvalue1=button1.getAttribute("class");
//		
//		if(buttonvalue1.contains("disabled")) {
//			System.out.println("Button is disabled ");
//		}else {
//			System.out.println("Button is Enabled ");
//		}
		
		
		// 10) IsDisplayed method visible
		
//		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
//		Thread.sleep(3000);
//
//		WebElement clickdisplayButton=driver.findElement(By.xpath("//*[text()='Start']"));
//		clickdisplayButton.click();
//
//		Thread.sleep(5000);
//
//		WebElement displayedButton=driver.findElement(By.id("finish"));
//
//		Boolean IsDisplayedButton= displayedButton.isDisplayed();
//
//		System.out.println("Is display method : "+IsDisplayedButton);

		
		
		// Locators 
		
		// id , className , Name , tagName , linkText , partialLinkText , xpath , css-selectors
		
		
		// xpath
		
		/* Absolute xpath ---> used with tags & Nodes alone
		 * e.g ., /tagName/tagName[1]/tagName
		 * 
		 * Relative xpath ---> specific to that element with their attributes
		 * e.g., //tagName[@ attributeName = property]
		 * 
		 * xpath functions : 
		 *   
		 *   1) contains()
		 *        //tagName[contains(text(),' ')]
		 *   2) starts-with()
		 *        //tagName[starts-with(text(),' ')]
		 *   3) text()
		 *       //tagName[text()=' ']
		 * 
		 * # Attribute based xpath 
		 *     
		 *     //tagName[@Attribute='value']
		 * 
		 * # Multiple Attribute based xpath 
		 *     
		 *     //tagName[@Attribute='value'][@Attribute='value']
		 * 
		 * # Attribute xpath with xpath functions 
		 * 
		 * -> contains() --> //tagName[contains(@Attribute,'value')]
		 * 
		 * -> starts-with() --> //tagName[starts-with(@Attribute,'value')]
		 * 
		 * -> text() --> //tagName[@Attribute='value'][text()='value']
		 * 
		 * 
		 * Conditional based xpath
		 * 
		 * AND ---> //tagName[@Attribute='value' and @Attribute='value']
		 * OR ---> //tagName[@Attribute='value' or @Attribute='value']
		 * ............... so on implementing on contains(),starts-with(), text() functions too..
		 * 
		 * 
		 */
		
		// Find Element vs ElementsBy ---> demoQA website 
		
//		driver.get("https://demoqa.com/automation-practice-form");
//		Thread.sleep(3000);
		
		// single Element
//		WebElement singleElement=driver.findElement(By.tagName("input"));
//		singleElement.sendKeys("nick");
		
		// Multiple Element
//		List<WebElement> multiElements=driver.findElements(By.tagName("input"));
//		
//		int i=1;
//		
//		for(WebElement values:multiElements) {
//			System.out.println("Iteration starts : "+i);
//			values.sendKeys("nick");
//			System.out.println("Iteration ended ");
//			i++;
//		}
		
		
	    //About link Elements
		
//		driver.get("https://demoqa.com/links");
//		Thread.sleep(3000);
		
//		driver.findElement(By.linkText("Home")).click();
		
//		driver.findElement(By.partialLinkText("Hom")).click();
		
//		String link1=driver.findElement(By.partialLinkText("Hom")).getAttribute("href");
//		System.out.println(link1);
		
		
		// Find no .of Links on webPage
//		List<WebElement> noOfLinks=driver.findElements(By.tagName("a"));
//		int noOfCount=noOfLinks.size();
//		System.out.println("No of links : "+noOfCount);
		
		
		// Find broken link and their responses code
//		driver.get("https://demoqa.com/links");
//		
//		List<WebElement> links11=driver.findElements(By.tagName("a"));
//		
//		for (WebElement webElement : links11) {
//			String url=webElement.getAttribute("href");
//			
//			URL urls = new URL(url);
//			HttpURLConnection httpconnection = (HttpURLConnection) urls.openConnection();
//			httpconnection.setConnectTimeout(5000);
//			httpconnection.connect();
//			
//			//if response code is 200 then it is valid link
//			
//			if(httpconnection.getResponseCode()==200) {
//				System.out.println(urls+" "+httpconnection.getResponseCode()+" "+httpconnection.getResponseMessage());
//			}else {
//				System.out.println(urls+" "+httpconnection.getResponseCode()+" "+httpconnection.getResponseMessage());
//
//			}
//			
//		}
		
		
		
		
		
		
	}

}
