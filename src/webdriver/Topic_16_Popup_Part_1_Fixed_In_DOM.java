package webdriver;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_16_Popup_Part_1_Fixed_In_DOM {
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
		
		//Search Turn off notification firefox selenium java
		/*FirefoxOptions ffOptions = new FirefoxOptions();
		ffOptions.setProfile(new FirefoxProfile());
		ffOptions.addPreference("dom.webnotifications.enabled", false);
		driver = new FirefoxDriver(ffOptions);*/
		
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.default_content_setting_values.notifications", 2);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	
	//@Test
	public void TC_01_Popup_In_DOM() {
		driver.get("https://ngoaingu24h.vn/");
		//sleepInSec(3);
		
		WebElement popupLogin = driver.findElement(By.cssSelector("div#modal-login-v1 div.modal-content"));
		
		//Verify popup is not displayed
		Assert.assertFalse(popupLogin.isDisplayed());
		
		//Click Login button
		driver.findElement(By.cssSelector("button.login_")).click();
		//sleepInSec(2);
		
		//Verify popup is displayed
		Assert.assertTrue(popupLogin.isDisplayed());
		
		//Input username and pw
		driver.findElement(By.cssSelector("input#account-input")).sendKeys("automationfc");
		driver.findElement(By.cssSelector("input#password-input")).sendKeys("automationfc");
		driver.findElement(By.cssSelector("button.btn-login-v1")).click();
		sleepInSec(1);
		
		//Verify error msg
		Assert.assertEquals(driver.findElement(By.cssSelector("div#modal-login-v1 div.error-login-panel")).getText(), "Tài khoản không tồn tại!");
	}
	
	@Test
	public void TC_02_Popup_In_DOM() {
		driver.get("https://skills.kynaenglish.vn/");
		sleepInSec(3);
		
		WebElement popupLogin = driver.findElement(By.cssSelector("div#k-popup-account-login"));
		
		//Verify popup is not displayed
		Assert.assertFalse(popupLogin.isDisplayed());
		
		//Click Login button
		driver.findElement(By.cssSelector("a.login-btn")).click();
		sleepInSec(2);
		
		//Verify popup is displayed
		Assert.assertTrue(popupLogin.isDisplayed());
		
		//Input username and pw
		driver.findElement(By.cssSelector("input#user-login")).sendKeys("automationfc@gmail.com");
		driver.findElement(By.cssSelector("input#user-password")).sendKeys("1234aaAA");
		driver.findElement(By.cssSelector("button#btn-submit-login")).click();
		sleepInSec(3);
		
		//Verify error msg
		Assert.assertEquals(driver.findElement(By.cssSelector("div#password-form-login-message")).getText(), "Sai tên đăng nhập hoặc mật khẩu");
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
