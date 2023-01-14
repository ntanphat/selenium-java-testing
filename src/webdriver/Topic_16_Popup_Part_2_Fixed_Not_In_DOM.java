package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_16_Popup_Part_2_Fixed_Not_In_DOM {
	WebDriver driver;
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
		//implicite wait is used to wait element is not in dom, interval 1s until timeout
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	}
	
	//@Test
	public void TC_01_Popup_Not_In_DOM_Tiki() {
		driver.get("https://tiki.vn/");
		sleepInSec(3);
		
		By popupLogin = By.cssSelector("div.ReactModal__Content");
		
		//Verify popup is not presented
		Assert.assertEquals(driver.findElements(popupLogin).size(), 0);
		
		//Click to open login popup 
		driver.findElement(By.xpath("//img[@alt='header_header_account_img']")).click();
		sleepInSec(2);
		
		Assert.assertTrue(driver.findElement(popupLogin).isDisplayed());
		driver.findElement(By.cssSelector("p.login-with-email")).click();
		sleepInSec(2);
		
		driver.findElement(By.xpath("//button[text()='Đăng nhập']")).click();
		sleepInSec(2);
		
		//Verify email passoword error msg
		Assert.assertTrue(driver.findElement(By.xpath("//span[@class='error-mess' and text()='Email không được để trống']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//span[@class='error-mess' and text()='Mật khẩu không được để trống']")).isDisplayed());
		
		//close popup
		driver.findElement(By.cssSelector("img.close-img")).click();
		sleepInSec(2);
		Assert.assertEquals(driver.findElements(popupLogin).size(), 0);
		
		}
	
	@Test
	public void TC_02_Popup_Not_In_DOM_Facebook() {
		driver.get("https://www.facebook.com/");
		sleepInSec(3);
		
		By popupLogin = By.cssSelector("div._8ien");
		
		//Verify popup is not presented
		//Assert.assertEquals(driver.findElements(popupLogin).size(), 0);
		
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();
		sleepInSec(2);
		
		//Verify popup is presented
		Assert.assertTrue(driver.findElement(popupLogin).isDisplayed());
		
		//Input information
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Felix");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Ng");
		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("felixnguyen@gmail.com");
		driver.findElement(By.xpath("//input[@name='reg_passwd__']")).sendKeys("1234aaAA");
		new Select(driver.findElement(By.id("day"))).selectByVisibleText("13");
		new Select(driver.findElement(By.id("month"))).selectByVisibleText("Tháng 4");
		new Select(driver.findElement(By.id("year"))).selectByVisibleText("1994");
		driver.findElement(By.xpath("//label[text()='Nam']/following-sibling::input")).click();
		sleepInSec(2);
		
		//Close popup 
		driver.findElement(By.xpath("//div[text()='Đăng ký']//parent::div/preceding-sibling::img")).click();
		sleepInSec(2);
		
		//Verify popup is not presented
		//Assert.assertEquals(driver.findElements(popupLogin).size(), 0);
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
