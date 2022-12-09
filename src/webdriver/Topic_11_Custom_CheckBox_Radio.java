package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_11_Custom_CheckBox_Radio {
	WebDriver driver;
	JavascriptExecutor jsExex;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		}else {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDriversW/chromedriver.exe");
		}
		driver = new ChromeDriver();
		jsExex = (JavascriptExecutor)driver;
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	//@Test
	public void TC_01() {
		driver.get("https://tiemchungcovid19.gov.vn/portal/register-person");
		sleepInSec(5);
		
		//Input tag is hidden and cannot interact with
		//But isSelected still work with input tag correctly
		driver.findElement(By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div/input")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div/input")).isSelected());
	}
	
	//@Test
	public void TC_02() {
		driver.get("https://tiemchungcovid19.gov.vn/portal/register-person");
		sleepInSec(5);
		
		//use other tag to click (span /div /label /..)
		//But isSelected still NOT work with others tag
		driver.findElement(By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div")).click();
		sleepInSec(5);
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div")).isSelected());
	}
	
	//@Test
	public void TC_03() {
		driver.get("https://tiemchungcovid19.gov.vn/portal/register-person");
		sleepInSec(5);
		
		//use other tag to click (span /div /label /..)
		//Use input tag to verify isSelected
		driver.findElement(By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div")).click();
		sleepInSec(5);
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div/input")).isSelected());
	}
	
	//@Test
	public void TC_04() {
		driver.get("https://tiemchungcovid19.gov.vn/portal/register-person");
		sleepInSec(5);
		
		//Input tag is hidden and cannot interact with
		//Use Javascript to click this hidden input
		//But isSelected still work with input tag correctly
		By radioButton = By.xpath("//div[text()='Đăng ký cho người thân']/preceding-sibling::div/input");
		jsExex.executeScript("arguments[0].click();", driver.findElement(radioButton));
		sleepInSec(3);
		Assert.assertTrue(driver.findElement(radioButton).isSelected());
	}
	
	@Test
	public void TC_05() {
		driver.get("https://docs.google.com/forms/d/e/1FAIpQLSfiypnd69zhuDkjKgqvpID9kwO29UCzeCVrGGtbNPZXQok0jA/viewform");
		sleepInSec(5);
		
		//use other tag to click (span /div /label /..)
		//Check HTML changed
		By radioCapital = By.cssSelector("div[aria-label='Hà Nội']");
		By radioProvine = By.cssSelector("div[aria-label='Quảng Ngãi']");
		jsExex.executeScript("arguments[0].click();", driver.findElement(radioCapital));
		sleepInSec(2);
		jsExex.executeScript("arguments[0].click();", driver.findElement(radioProvine));
		sleepInSec(2);
		//Verify - option 1
		Assert.assertTrue(driver.findElement(By.cssSelector("div[data-value='Hà Nội'][aria-checked='true']")).isDisplayed());
		
		//Verify - Option 2
		Assert.assertEquals(driver.findElement(radioProvine).getAttribute("aria-checked"), "true");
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
