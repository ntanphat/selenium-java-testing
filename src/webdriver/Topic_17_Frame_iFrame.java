package webdriver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ById;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_17_Frame_iFrame {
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
		
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.default_content_setting_values.notifications", 2);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		driver = new ChromeDriver(options);
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	//@Test
	public void TC_01() {
		driver.get("https://skills.kynaenglish.vn/");
		sleepInSec(3);
		
		Assert.assertTrue(driver.findElement(By.cssSelector("div.fanpage iframe")).isDisplayed());
		
		//Switch to iframe
		//driver.switchTo().frame(0);
		driver.switchTo().frame(driver.findElement(By.cssSelector("div.fanpage iframe")));
		
		//Get number of likes
		System.out.println(driver.findElement(By.xpath("//a[text()='Kyna.vn']/parent::div/following-sibling::div")).getText());
		
		//switch back to main page
		driver.switchTo().defaultContent();
		
		//Switch to chat iframe
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe#cs_chat_iframe")));
		
		driver.findElement(By.cssSelector("div.button_bar")).click();
		//sleepInSec(3);
		
		driver.findElement(By.cssSelector("input.input_name")).sendKeys("Tester");
		driver.findElement(By.cssSelector("input.input_phone")).sendKeys("0987654321");
		
		new Select(driver.findElement(By.cssSelector("select#serviceSelect"))).selectByVisibleText("HỖ TRỢ KỸ THUẬT");
		sleepInSec(1);
		driver.findElement(By.xpath("//textarea[@name='message']")).sendKeys("test");
		//driver.findElement(By.cssSelector("input.submit")).click();
		sleepInSec(3);
		
		//switch back to main page
		driver.switchTo().defaultContent();
		
		//Search text
		String searchText = "Excel";
		driver.findElement(By.cssSelector("input#live-search-bar")).sendKeys(searchText);
		driver.findElement(By.cssSelector("button.search-button")).click();
		sleepInSec(3);
		
		List<WebElement> courses = driver.findElements(By.cssSelector("div.content>h4"));
		for (WebElement course : courses) {
			Assert.assertTrue(course.getText().contains(searchText));
		}
	}
	
	public void TC_02_iFrame() {
		//switch to frame 1
		driver.switchTo().frame(0);
		
		//switch to frame 2 on frame 1
		driver.switchTo().frame(2);
		
		//back to frame 1, not support back to main page
		driver.switchTo().parentFrame();
		
		//switch to main page
		driver.switchTo().defaultContent();
	}
	
	@Test
	public void TC_03_Frame() {
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		sleepInSec(3);
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='login_page']")));
		driver.findElement(By.xpath("//input[@name='fldLoginUserId']")).sendKeys("FelixNg");
		driver.findElement(By.cssSelector("a.login-btn")).click();
		
		driver.switchTo().defaultContent();
		sleepInSec(5);
		
		Assert.assertTrue(driver.findElement(By.cssSelector("input#keyboard")).isDisplayed());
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
