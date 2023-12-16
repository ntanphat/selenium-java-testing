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

public class Topic_25_Wait_P5_Explicit_Wait {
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

		driver.manage().window().maximize();
	}

	public void TC_01_Wait_For_Attribute_Contain_ToBe_Value() {
		driver.get("http://live.techpanda.org/");
		explicitWait = new WebDriverWait(driver, 30);

		// Wait until element contain attribute
		explicitWait.until(ExpectedConditions.attributeContains(By.cssSelector("input#search"), "placeholder",
				"Search entire store here"));
		explicitWait.until(ExpectedConditions.attributeToBe(By.cssSelector("input#search"), "placeholder",
				"Search entire store here..."));

		// Be affected by Implicit Wait on FindElement function
		explicitWait.until(ExpectedConditions.attributeContains(driver.findElement(By.cssSelector("input#search")),
				"placeholder", "Search entire store here..."));

		// Verify without wait
		Assert.assertEquals(driver.findElement(By.cssSelector("input#search")).getAttribute("placeholder"),
				"Search entire store here...");
	}

	public void TC_02_Wait_For_Element_Clickable() {
		driver.get("https://automationfc.github.io/dynamic-loading/");
		explicitWait = new WebDriverWait(driver, 30);

		explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div#start>button")));
	}

	public void TC_03_Wait_For_Element_Selected() {
		explicitWait = new WebDriverWait(driver, 30);
		driver.get("https://automationfc.github.io/multiple-fields/");
		explicitWait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector("input.form-checkbox"), 29));
		List<WebElement> allCheckBoxes = driver.findElements(By.cssSelector("input.form-checkbox"));

		// Select all checkboxes
		for (WebElement checkbox : allCheckBoxes) {
			checkbox.click();
		}

		// Verify selected check box
		for (WebElement checkbox : allCheckBoxes) {
			explicitWait.until(ExpectedConditions.elementToBeSelected(checkbox));
			Assert.assertTrue(checkbox.isSelected());
		}

	}

	@Test
	public void TC_07_Timeout_Less_Than_5_Seconds() {
		explicitWait = new WebDriverWait(driver, 3);
		driver.get("https://automationfc.github.io/dynamic-loading/");
		driver.findElement(By.cssSelector("div#start>button")).click();
		//Wait for loading bar is invisibled
		explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div#loading")));
		//Wait for text is displayed
		explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("div#finish>h4")));
		explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("div#finish>h4"), "Hello World!"));
		Assert.assertEquals(driver.findElement(By.cssSelector("div#finish>h4")).getText(),"Hello World!");
	}

	@Test
	public void TC_08_Timeout_Equal_5_Seconds() {
		explicitWait = new WebDriverWait(driver, 5);
		driver.get("https://automationfc.github.io/dynamic-loading/");
		driver.findElement(By.cssSelector("div#start>button")).click();
		
		explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div#loading")));
		
		explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("div#finish>h4")));
		explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("div#finish>h4"), "Hello World!"));
		
		Assert.assertEquals(driver.findElement(By.cssSelector("div#finish>h4")).getText(),"Hello World!");
	}

	@Test
	public void TC_09_Timeout_More_Than_5_Seconds() {
		explicitWait = new WebDriverWait(driver, 10);
		driver.get("https://automationfc.github.io/dynamic-loading/");
		driver.findElement(By.cssSelector("div#start>button")).click();
		
		explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div#loading")));
		
		explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("div#finish>h4")));
		explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("div#finish>h4"), "Hello World!"));
		
		Assert.assertEquals(driver.findElement(By.cssSelector("div#finish>h4")).getText(),"Hello World!");
	}

	public void TC_04_Wait_For_Frame() {
		explicitWait = new WebDriverWait(driver, 10);
		driver.get("https://netbanking.hdfcbank.com/netbanking/");

		// Switch to frame
		explicitWait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.name("login_page")));
		// driver.switchTo().frame("login_page");

		// Input data
		driver.findElement(By.xpath("//input[@name='fldLoginUserId']")).sendKeys("FelixNg");
		driver.findElement(By.cssSelector("a.login-btn")).click();

		// Switch to default frame
		driver.switchTo().defaultContent();

		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#keyboard")));
		Assert.assertTrue(driver.findElement(By.cssSelector("input#keyboard")).isDisplayed());
	}

	public void TC_05_Wait_For_GetText() {
		driver.get("http://live.techpanda.org/");
		explicitWait = new WebDriverWait(driver, 10);
		// Click My Account
		explicitWait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='footer']//a[text()='My Account']")));
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();

		// Click button Login
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button#send2")));
		driver.findElement(By.cssSelector("button#send2")).click();

		// Verify Error Msg
		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#advice-required-entry-email")));
		explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("div#advice-required-entry-email"), "This is a required field."));
		Assert.assertTrue(driver.findElement(By.cssSelector("div#advice-required-entry-email")).isDisplayed());
		
		explicitWait.until(ExpectedConditions.textToBe(By.cssSelector("div#advice-required-entry-pass"), "This is a required field."));
		Assert.assertTrue(driver.findElement(By.cssSelector("div#advice-required-entry-pass")).isDisplayed());

	}

	public void TC_06_URL_Title() {
		explicitWait = new WebDriverWait(driver, 10);
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account']")).click();
		
		explicitWait.until(ExpectedConditions.urlContains("/customer/account/login/"));
		String urlLogin = driver.getCurrentUrl();
		Assert.assertEquals(urlLogin, "http://live.techpanda.org/index.php/customer/account/login/");
		
		//Click Create Account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		explicitWait.until(ExpectedConditions.urlContains("/customer/account/create/"));
		
		String urlRegister = driver.getCurrentUrl();
		Assert.assertEquals(urlRegister, "http://live.techpanda.org/index.php/customer/account/create/");

		
		//Title
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account']")).click();
		explicitWait.until(ExpectedConditions.titleIs("Customer Login"));
		
		String titleLogin = driver.getTitle();
		Assert.assertEquals(titleLogin, "Customer Login");
		
		//Click Create Account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		explicitWait.until(ExpectedConditions.titleIs("Create New Customer Account"));
		
		String titleRegister = driver.getTitle();
		Assert.assertEquals(titleRegister, "Create New Customer Account");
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
