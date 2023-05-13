package webdriver;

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

public class Topic_21_Wait_P1_Element_Status {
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

		// Wait for status of element (specific)
		explicitWait = new WebDriverWait(driver, 30);

		// Wait for findElement (general)
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	// @Test
	public void TC_01_Visible_Displayed() {
		driver.get("https://www.facebook.com/");
		// Condition: Element exist in dom and display on UI
		// sleepInSec(2);
		// Wait check box is display before sendKeys
		// Waiting time is 30s
		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#email")));
		driver.findElement(By.cssSelector("input#email")).sendKeys("tester@gmail.com");
	}

	// @Test
	public void TC_02_Invisible_UnDisplayed_I() {
		driver.get("https://www.facebook.com/");
		// Condtion: Element is not display but still exist in dom
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();

		// Wait Confirm Email Textbox is not displayed 30s
		explicitWait.until(
				ExpectedConditions.invisibilityOfElementLocated(By.xpath("//input[@name='reg_email_confirmation__']")));

		// Input email to show confirmation email
		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("tester@gmail.com");
		explicitWait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='reg_email_confirmation__']")));
	}

	//@Test
	public void TC_02_Invisible_UnDisplayed_II() {
		driver.get("https://www.facebook.com/");
		// Condtion: Element is not display and not exist in dom

		// Wait Confirm Email Textbox is not displayed 30s
		explicitWait.until(
				ExpectedConditions.invisibilityOfElementLocated(By.xpath("//input[@name='reg_email_confirmation__']")));

	}

	//@Test
	public void TC_03_Presence_I() {
		//USE THIS CONDITION WHEN EXPECTED ELEMENT IS EXISTED ON DOM
		driver.get("https://www.facebook.com/");
		// Condition: Element exist in dom and display on UI
		explicitWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#email")));
		// Condtion: Element is not display but still exist in dom
	}

	//@Test
	public void TC_03_Presence_II() {
		driver.get("https://www.facebook.com/");
		// Condtion: Element is not display but still exist in dom
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();

		// Wait Confirm Email Textbox is not displayed 30s
		explicitWait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='reg_email_confirmation__']")));
	}

	@Test
	public void TC_05_Staleness() {
		driver.get("https://www.facebook.com/");
		//STEP 1: GET ELEMENT
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();
		
		explicitWait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='reg_email_confirmation__']")));
		
		WebElement confirmationEmailTextbox = driver.findElement(By.xpath("//input[@name='reg_email_confirmation__']"));
		
		driver.findElement(By.xpath("//div[text()='Đăng ký']/parent::div/preceding-sibling::img")).click();
		
		//Wait element is staleness
		//staleness = invisible, and must be found before
		explicitWait.until(ExpectedConditions.stalenessOf(confirmationEmailTextbox));
		
		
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
