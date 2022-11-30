package webdriver;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_09_Custome_DropDownList {
	WebDriver driver;
	WebDriverWait explicitWait;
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
		explicitWait = new WebDriverWait(driver, 30);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	@Test
	public void TC_01_JQuery() {
		driver.get("https://jqueryui.com/resources/demos/selectmenu/default.html");
		
		//1. Click location to expand drop down list
		driver.findElement(By.id("speed-button")).click();
		//2. Wait element to visible - Select locator is presented all elements
		explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("ul#speed-menu li.ui-menu-item div")));
		
		List<WebElement> speedDropDownItems = driver.findElements(By.cssSelector("ul#speed-menu li.ui-menu-item div"));
		
		for (WebElement tmpItem : speedDropDownItems) {
			String itemText = tmpItem.getText();
			System.out.println(itemText);
			if(itemText.equals("Medium")) {
				tmpItem.click();
			}
		}
		
	}
	
	@AfterClass
	public void afterClass() {
		driver.close();
	}
}
