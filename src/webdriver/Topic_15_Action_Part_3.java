package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_15_Action_Part_3 {
	WebDriver driver;
	Actions action;
	JavascriptExecutor jsExec;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.gecko.driver", prjPath + "/browserDrivers/geckodriver");
		} else {
			System.setProperty("webdriver.gecko.driver", prjPath + "/browserDriversW/geckodriver.exe");
		}
		driver = new FirefoxDriver();
		action = new Actions(driver);
		jsExec = (JavascriptExecutor) driver;
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		//driver.manage().window().maximize();
	}
	
	//@Test
	public void TC01_Double_Click() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		sleepInSec(3);
		
		//Scroll to view
		jsExec.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//button[text()='Double click me']")));
		sleepInSec(1);
		
		action.doubleClick(driver.findElement(By.xpath("//button[text()='Double click me']"))).perform();
		sleepInSec(3);
		Assert.assertEquals(driver.findElement(By.cssSelector("p#demo")).getText(), "Hello Automation Guys!");
	}
	
	//@Test
	public void TC03_Right_Click() {
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		sleepInSec(3);
		
		action.contextClick(driver.findElement(By.cssSelector("span.context-menu-one"))).perform();
		sleepInSec(1);
		action.moveToElement(driver.findElement(By.xpath("//li/span[text()='Quit']"))).perform();
		
		//Verify hover successfully
		Assert.assertTrue(driver.findElement(By.xpath("//li[contains(@class,'context-menu-hover')]/span[text()='Quit']")).isDisplayed());
		
		//Click button
		driver.findElement(By.cssSelector("li.context-menu-icon-quit")).click();
		sleepInSec(1);
		
		driver.switchTo().alert().accept();
		sleepInSec(3);
		
		//Verify not hover
		Assert.assertFalse(driver.findElement(By.cssSelector("li.context-menu-icon-quit")).isDisplayed());
	}
	
	//@Test
	public void TC04_Drag_And_Drop_HTML4() {
		driver.get("https://automationfc.github.io/kendo-drag-drop/");
		sleepInSec(3);
		
		WebElement bigCircle = driver.findElement(By.cssSelector("div#droptarget"));
		WebElement smallCircle = driver.findElement(By.cssSelector("div#draggable"));
		
		action.dragAndDrop(smallCircle, bigCircle).perform();
		sleepInSec(3);
		
		//Verify text
		Assert.assertEquals(bigCircle.getText(), "You did great!");
		
		//Verify Color
		String bigCircleRNG = bigCircle.getCssValue("background-color");
		System.out.println(bigCircleRNG);
		
		String bigCircleHEXA = Color.fromString(bigCircleRNG).asHex();
		System.out.println(bigCircleHEXA);
		
		bigCircleHEXA = bigCircleHEXA.toLowerCase();
		
		Assert.assertEquals(bigCircleHEXA, "#03a9f4");
	}
	
	@Test
	public void TC05_Drag_And_Drop_HTML5() {
		driver.get("https://automationfc.github.io/kendo-drag-drop/");
		sleepInSec(3);
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}
	
	public void sleepInSec(long timeInSec) {
		try {
			Thread.sleep(timeInSec * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
