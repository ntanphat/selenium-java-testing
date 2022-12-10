package webdriver;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_12_Alert {
	WebDriver driver;
	Alert alert;
	WebDriverWait explicitWait;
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
		explicitWait = new WebDriverWait(driver, 10);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	//@Test
	public void TC_01_Accept_Alert() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		sleepInSec(3);
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		//Option 1 - Switch to Alert and interact with
		//alert = driver.switchTo().alert();
		
		//Option 2 - Wait until alert is Displayed, switch to alert and interact
		alert = explicitWait.until(ExpectedConditions.alertIsPresent());
		
		//Verify alert content
		Assert.assertEquals(alert.getText(), "I am a JS Alert");
		
		//Click Accept
		alert.accept();
		
		//Verify Click Aceept successfully
		Assert.assertEquals(driver.findElement(By.cssSelector("p#result")).getText(), "You clicked an alert successfully");
	}
	
	//@Test
	public void TC_02_Confirm_Alert() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		sleepInSec(3);
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		
		//Option 1 - Switch to Alert and interact with
		//alert = driver.switchTo().alert();
		
		//Option 2 - Wait until alert is Displayed, switch to alert and interact
		alert = explicitWait.until(ExpectedConditions.alertIsPresent());
		
		//Verify alert content
		Assert.assertEquals(alert.getText(), "I am a JS Confirm");
		
		//Click Accept
		alert.dismiss();
		
		//Verify Click Aceept successfully
		Assert.assertEquals(driver.findElement(By.cssSelector("p#result")).getText(), "You clicked: Cancel");
	
	}
	
	//@Test
	public void TC_03_Prompt_Alert() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		sleepInSec(3);
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		//Option 1 - Switch to Alert and interact with
		//alert = driver.switchTo().alert();
		
		//Option 2 - Wait until alert is Displayed, switch to alert and interact
		alert = explicitWait.until(ExpectedConditions.alertIsPresent());
		
		//Verify alert content
		Assert.assertEquals(alert.getText(), "I am a JS prompt");
		
		//Send text to Alert
		String txt = "Automation FC";
		alert.sendKeys(txt);
		
		//Click Accept
		alert.accept();
		
		//Verify Click Aceept successfully
		Assert.assertEquals(driver.findElement(By.cssSelector("p#result")).getText(), "You entered: " + txt);
	
	}
	
	@Test
	public void TC_04_Authentication_Alert() {
		String url = "https://the-internet.herokuapp.com";
		driver.get(url);
		sleepInSec(3);
		String authenUrl = driver.findElement(By.xpath("//a[text()='Basic Auth']")).getAttribute("href");
		//System.out.println(authenUrl);
		
		//Option 1 - Input username and password into url
		//Format: https://username:pwd@the-internet.herokuapp.com/basic_auth
		System.out.println(insertUserPwdToUrl(authenUrl,"admin","admin"));
		driver.get(insertUserPwdToUrl(authenUrl,"admin","admin"));
		sleepInSec(5);
		
		//Verify
		Assert.assertTrue(driver.findElement(By.cssSelector("div#content p")).getText().contains("Congratulations! You must have the proper credentials."));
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
	
	public String insertUserPwdToUrl (String url, String username, String pwd) {
		//Format: https://username:pwd@the-internet.herokuapp.com/basic_auth
		String[] arrUrl = url.split("//");
		String newUrl = arrUrl[0] + "//" + username + ":" + pwd + "@" + arrUrl[1];
		return newUrl;
	}
}
