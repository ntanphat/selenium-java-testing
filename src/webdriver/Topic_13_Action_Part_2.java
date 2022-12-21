package webdriver;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_13_Action_Part_2 {
	WebDriver driver;
	Actions action;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		} else {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDriversW/chromedriver.exe");
		}
		driver = new ChromeDriver();
		action = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	//@Test
	public void TC_01_Click_And_Hold() {
		driver.get("https://automationfc.github.io/jquery-selectable/");
		
		List<WebElement> lstNumber = driver.findElements(By.cssSelector("ol#selectable>li"));
		
		// 1 - Click and hold number 1
		action.clickAndHold(lstNumber.get(0))
		// 2 - Move to number 8
		.moveToElement(lstNumber.get(7))
		// 3 - Release mouse
		.release()
		.perform();
		
		sleepInSec(2);
		//Verify selected items
		List<WebElement> lstSelectedNumner = driver.findElements(By.cssSelector("ol#selectable>li.ui-selected"));
		Assert.assertEquals(lstSelectedNumner.size(), 8);
	}
	
	@Test
	public void TC_01_Click_And_Hold_Random() {
		driver.get("https://automationfc.github.io/jquery-selectable/");
		
		List<WebElement> lstNumber = driver.findElements(By.cssSelector("ol#selectable>li"));
		
		Keys keyControl;
		if (osName.contains("Mac")) {
			keyControl = Keys.COMMAND;
		} else {
			keyControl = Keys.CONTROL;
		}
		// 1 - Click and hold Ctrl Button
		action.keyDown(keyControl).perform();
		
		// 2 - Click random number
		action.click(lstNumber.get(0)).perform();
		action.click(lstNumber.get(2)).perform();
		action.click(lstNumber.get(4)).perform();
		
		//3 - Release button
		action.keyUp(keyControl).perform();
		
		sleepInSec(3);
		
		//Verify selected items
		List<WebElement> lstSelectedNumner = driver.findElements(By.cssSelector("ol#selectable>li.ui-selected"));
		Assert.assertEquals(lstSelectedNumner.size(), 3);
	}
	@AfterClass
	public void afterClass() {
		driver.quit();
	}
	
	public void sleepInSec (long timeInSec) {
		try {
			Thread.sleep(timeInSec * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
