package webdriver;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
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
	
	//@Test
	public void TC_01_JQuery() {
		driver.get("https://jqueryui.com/resources/demos/selectmenu/default.html");
		
		//Select Speed DropDownList
		selectItemInDropDownList("#speed-button", "ul#speed-menu li.ui-menu-item div", "Medium");
		Assert.assertEquals(driver.findElement(By.cssSelector("span#speed-button span.ui-selectmenu-text")).getText(), "Medium");
		sleepInSec(5);
		
		//Select Title DDL
		selectItemInDropDownList("#salutation-button", "ul#salutation-menu li.ui-menu-item div", "Dr.");
		Assert.assertEquals(driver.findElement(By.cssSelector("span#salutation-button span.ui-selectmenu-text")).getText(), "Dr.");
		sleepInSec(5);
		
		selectItemInDropDownList("#salutation-button", "ul#salutation-menu li.ui-menu-item div", "Prof.");
		Assert.assertEquals(driver.findElement(By.cssSelector("span#salutation-button span.ui-selectmenu-text")).getText(), "Prof.");
		sleepInSec(5);
	}
	
	//@Test
	public void TC_02_ReactJS() {
		driver.get("https://react.semantic-ui.com/maximize/dropdown-example-selection/");
		
		selectItemInDropDownList("i.dropdown.icon", "span.text", "Elliot Fu");
		Assert.assertEquals(driver.findElement(By.cssSelector("div.text")).getText(), "Elliot Fu");
		sleepInSec(5);
		
		selectItemInDropDownList("i.dropdown.icon", "span.text", "Stevie Feliciano");
		Assert.assertEquals(driver.findElement(By.cssSelector("div.text")).getText(), "Stevie Feliciano");
		sleepInSec(5);
	}
	
	//@Test
	public void TC_03_VueJS() {
		driver.get("https://mikerodham.github.io/vue-dropdowns/");
		
		selectItemInDropDownList("li.dropdown-toggle", "ul.dropdown-menu a", "Second Option");
		Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText().trim(), "Second Option");
		sleepInSec(5);
		
		selectItemInDropDownList("li.dropdown-toggle", "ul.dropdown-menu a", "First Option");
		Assert.assertEquals(driver.findElement(By.cssSelector("li.dropdown-toggle")).getText(), "First Option");
		sleepInSec(5);
	}
	
	@Test
	public void TC_04_Editable() {
		driver.get("https://react.semantic-ui.com/maximize/dropdown-example-search-selection/");
		
		enterAndSelectItemInDropDownList("input.search", "span.text", "Australia");
		Assert.assertEquals(driver.findElement(By.cssSelector("div.text")).getText().trim(), "Australia");
		sleepInSec(5);
		
		enterAndSelectItemInDropDownList("input.search", "span.text", "Angola");
		Assert.assertEquals(driver.findElement(By.cssSelector("div.text")).getText().trim(), "Angola");
		sleepInSec(5);
		
	}
	
	@AfterClass
	public void afterClass() {
		driver.close();
	}
	
	public void sleepInSec(long timeInSec) {
		try {
			Thread.sleep(timeInSec * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void selectItemInDropDownList(String parentCss, String allItemsCss, String expectedItem) {
		//1. Click location to expand drop down list
		driver.findElement(By.cssSelector(parentCss)).click();
		//2. Wait element to visible - Select locator is presented all elements
		explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(allItemsCss)));
		
		List<WebElement> speedDropDownItems = driver.findElements(By.cssSelector(allItemsCss));
		
		for (WebElement tmpItem : speedDropDownItems) {
			//System.out.println(itemText);
			if(tmpItem.getText().trim().equals(expectedItem)) {
				tmpItem.click();
				break;
			}
		}
	}

	public void enterAndSelectItemInDropDownList(String textBoxCss, String allItemsCss, String expectedItem) {
		//1. Enter text and select matching expected text
		driver.findElement(By.cssSelector(textBoxCss)).clear();
		driver.findElement(By.cssSelector(textBoxCss)).sendKeys(expectedItem);
		sleepInSec(1);
		
		//2. Wait element to visible - Select locator is presented all elements
		explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(allItemsCss)));
		
		List<WebElement> speedDropDownItems = driver.findElements(By.cssSelector(allItemsCss));
		
		for (WebElement tmpItem : speedDropDownItems) {
			//System.out.println(itemText);
			if(tmpItem.getText().trim().equals(expectedItem)) {
				tmpItem.click();
				break;
			}
		}
	}

}
