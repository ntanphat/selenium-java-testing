package webdriver;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_06_WebElement_P3 {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	//Create login information
	Random rand = new Random();
	String email = "ntphat" + rand.nextInt(9999) + "@gmail.net";
	String password = "1234aaAA";
	String firstName = "Phat";
	String middleName = "Tan";
	String lastName = "Nguyen";
	String fullName = firstName + " " + middleName + " " + lastName;
	
	
	@BeforeClass
	public void beforeClass() {
		//System.out.println(osName);
		//System.out.println(prjPath);
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		} else {
			System.setProperty("webdriver.chrome.driver", prjPath + "//browserDrivers//chromedriver.exe");
		}
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	//@Test
	public void TC_01_Login_Empty_Email_Password() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();
		sleepInSec(2);
		
		//Click button Login
		driver.findElement(By.cssSelector("button#send2")).click();
		sleepInSec(2);
		
		//Verify Error Msg
		Assert.assertTrue(driver.findElement(By.cssSelector("div#advice-required-entry-email")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.cssSelector("div#advice-required-entry-pass")).isDisplayed());
		
	}
	
	//@Test
	public void TC_02_Login_Invalid_Email() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();
		sleepInSec(2);
		
		//Input email and password
		driver.findElement(By.cssSelector("input#email")).sendKeys("1234@1234.12345");
		driver.findElement(By.cssSelector("input#pass")).sendKeys("1234567");
		
		//Click button Login
		driver.findElement(By.cssSelector("button#send2")).click();
		sleepInSec(2);
		
		//Verify error msg
		Assert.assertEquals(driver.findElement(By.cssSelector("div#advice-validate-email-email")).getText(), "Please enter a valid email address. For example johndoe@domain.com.");
	}
	
	//@Test
	public void TC_03_Invalid_Password() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();
		sleepInSec(2);
		
		//Input email and password
		driver.findElement(By.cssSelector("input#email")).sendKeys("ntphat134@gmail.com");
		driver.findElement(By.cssSelector("input#pass")).sendKeys("123");
		
		//Click button Login
		driver.findElement(By.cssSelector("button#send2")).click();
		sleepInSec(2);
		
		//Verify error msg
		Assert.assertEquals(driver.findElement(By.cssSelector("div#advice-validate-password-pass")).getText(), "Please enter 6 or more characters without leading or trailing spaces.");
	}
	
	//@Test
	public void TC_04_Invalid_Email_Password() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();
		sleepInSec(2);
		
		//Input email and password
		driver.findElement(By.cssSelector("input#email")).sendKeys("ntphat134@gmail.com");
		driver.findElement(By.cssSelector("input#pass")).sendKeys("1234aaBB");
		
		//Click button Login
		driver.findElement(By.cssSelector("button#send2")).click();
		sleepInSec(2);
		
		//Verify error msg
		Assert.assertEquals(driver.findElement(By.cssSelector("li.error-msg")).getText(), "Invalid login or password.");
	}
	
	@Test
	public void TC_05_Create_New_Account() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();
		sleepInSec(2);
		
		//Click Create new account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		sleepInSec(2);
		
		//Input data
		driver.findElement(By.id("firstname")).sendKeys(firstName);
		driver.findElement(By.id("middlename")).sendKeys(middleName);
		driver.findElement(By.id("lastname")).sendKeys(lastName);
		driver.findElement(By.id("email_address")).sendKeys(email);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("confirmation")).sendKeys(password);
		driver.findElement(By.xpath("//button[@title='Register']")).click();
		sleepInSec(2);
		
		//Verify Register successfully
		Assert.assertEquals(driver.findElement(By.cssSelector("li.success-msg")).getText(),"Thank you for registering with Main Website Store.");
		Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Contact Information']/parent::div/following::div")).getText()
				.contains(fullName));
		Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Contact Information']/parent::div/following::div")).getText()
				.contains(email));
		
		//Logout
		driver.findElement(By.cssSelector("div.account-cart-wrapper")).click();
		sleepInSec(2);
		driver.findElement(By.xpath("//a[text()='Log Out']")).click();
		sleepInSec(2);
		
		//Verify back to Home page
		Assert.assertTrue(driver.findElement(By.xpath("//img[contains(@src,'logo.png')]")).isDisplayed());
	}
	
	@Test
	public void TC_06_Login_Valid_Info() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[text()='My Account']")).click();
		sleepInSec(2);
		
		//Login
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("pass")).sendKeys(password);
		
		//Click button Login
		driver.findElement(By.cssSelector("button#send2")).click();
		sleepInSec(2);
		
		//Verify account information
		Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Contact Information']/parent::div/following::div")).getText()
				.contains(fullName));
		Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Contact Information']/parent::div/following::div")).getText()
				.contains(email));
	}
	
	public void sleepInSec(long timeInSec) {
		try {
			Thread.sleep(timeInSec * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}
}
