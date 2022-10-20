package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_05_WebElement_P2 {

	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		}
		else {
			System.setProperty("webdriver.chrome.driver", prjPath + "//browserDriversW//chromedriver.exe");
		}
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();	
	}
	
	@Test
	public void TC_01_URL() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account']")).click();
		sleepInSec(2);
		
		String urlLogin = driver.getCurrentUrl();
		Assert.assertEquals(urlLogin, "http://live.techpanda.org/index.php/customer/account/login/");
		
		//Click Create Account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		sleepInSec(2);
		
		String urlRegister = driver.getCurrentUrl();
		Assert.assertEquals(urlRegister, "http://live.techpanda.org/index.php/customer/account/create/");
	}
	
	@Test
	public void TC_02_Title() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account']")).click();
		sleepInSec(2);
		
		String titleLogin = driver.getTitle();
		Assert.assertEquals(titleLogin, "Customer Login");
		
		//Click Create Account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		sleepInSec(2);
		
		String titleRegister = driver.getTitle();
		Assert.assertEquals(titleRegister, "Create New Customer Account");
	}
	
	@Test
	public void TC_03_Navigate() {	
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account']")).click();
		sleepInSec(2);
		
		//Click Create Account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		sleepInSec(2);
		
		//Back to Login Page
		driver.navigate().back();
		sleepInSec(2);
		
		String titleLogin = driver.getTitle();
		Assert.assertEquals(titleLogin, "Customer Login");
		
		//Forward to Register page
		driver.navigate().forward();
		sleepInSec(2);
		
		String titleRegister = driver.getTitle();
		Assert.assertEquals(titleRegister, "Create New Customer Account");
	}
	
	@Test
	public void TC_04_Page_Source_HTML() {
		driver.get("http://live.techpanda.org/");
		
		//Click My Account
		driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account']")).click();
		sleepInSec(2);
				
		//Verify HTML contain text
		String pageSource = driver.getPageSource();
		Assert.assertTrue(pageSource.contains("Login or Create an Account"));
		
		//Click Create Account
		driver.findElement(By.xpath("//a[@title='Create an Account']")).click();
		sleepInSec(2);
		
		pageSource = driver.getPageSource();
		Assert.assertTrue(pageSource.contains("Create an Account"));
		
		
		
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
