package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//NO RUN
public class Topic_05_WebElement {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
		
	@BeforeClass
	public void beforeClass() {
		if(osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "");
		}else {
			System.setProperty("webdriver.chrome.driver", prjPath + "");
		}
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	@Test
	public void TC_01_WebElement() {
		driver.get("https://demo.nopcommerce.com/login?returnUrl=%2F");
		
		WebElement element = driver.findElement(By.id(""));
		
		//Clear text box, text area
		element.clear();
		//Input data
		element.sendKeys("");
		//Click button, check box, radio button,..
		element.click();
		//Get element attribute
		String text = element.getAttribute("");
		//CSS attribute text-align: center; font-size: 15px;
		String cssValue = element.getCssValue("font-size");
		
		//Location of element on web
		Point point = element.getLocation();
		point.getX();
		point.getY();
		
		//Location of element
		Dimension di = element.getSize();
		di.getHeight();
		di.getWidth();
		
		//Location + size
		Rectangle rect = element.getRect();
		rect.getHeight();
		rect.getWidth();
		rect.getX();
		rect.getY();
		
		//Screenshot in case failed testcase
		element.getScreenshotAs(OutputType.FILE);
		element.getScreenshotAs(OutputType.BYTES);
		element.getScreenshotAs(OutputType.BASE64);
		//get HTML tag of element
		element.getTagName();
		driver.findElement(By.id("")); //dont know tag name of element by ID
		//get text label, message,..
		element.getText();
		
		//Verify element is display or not
		Assert.assertTrue(element.isDisplayed());
		//Verify element is enable or disable
		Assert.assertTrue(element.isEnabled());
		//Verify element is selected or not, radio button, check box
		Assert.assertTrue(element.isSelected());
		
		//Submit after input text box
		element.submit();
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}
}
