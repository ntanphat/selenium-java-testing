package webdriver;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_18_Window_Tab {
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
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	// @Test
	public void TC_01_Github_With_Two_Window_Tab() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		sleepInSec(3);

		// Get current window - Github
		String githubID = driver.getWindowHandle();
		System.out.println("Github ID = " + githubID);
		System.out.println("Window Title - Github: " + driver.getTitle());

		// Click on google link and switch to tab
		driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();
		sleepInSec(2);
		switchToWindowByID(githubID);
		System.out.println("Window Title - Google: " + driver.getTitle());

		// Back to Github page
		String googleID = driver.getWindowHandle();
		System.out.println("Google ID = " + googleID);
		switchToWindowByID(googleID);
		System.out.println("Window Title - Github: " + driver.getTitle());
	}

	//@Test
	public void TC_02_Github_With_Over_Two_Window_Tab() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		sleepInSec(3);

		// Get current window - Github
		String githubID = driver.getWindowHandle();
		System.out.println("Github ID = " + githubID);
		System.out.println("Window Title - Github: " + driver.getTitle());

		// Click on google link and switch to tab
		driver.findElement(By.xpath("//a[text()='GOOGLE']")).click();
		sleepInSec(2);
		switchToWindowByTitle("Google");
		System.out.println("Window Title - Google: " + driver.getTitle());

		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Automation FC");
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys(Keys.ENTER);
		sleepInSec(3);

		// Back To github page
		switchToWindowByTitle("Selenium WebDriver");
		System.out.println("Window Title - Github: " + driver.getTitle());

		// Click FB link and switch to FB
		driver.findElement(By.xpath("//a[text()='FACEBOOK']")).click();
		sleepInSec(2);
		switchToWindowByTitle("Facebook - Đăng nhập hoặc đăng ký");
		System.out.println("Window Title - Facebook: " + driver.getTitle());
		driver.findElement(By.cssSelector("input#email")).sendKeys("felix@gmail.com");

		// Back to Github
		switchToWindowByTitle("Selenium WebDriver");
		// Click Tiki link and switch to Tiki
		driver.findElement(By.xpath("//a[text()='TIKI']")).click();
		sleepInSec(2);
		switchToWindowByTitle("Tiki - Mua hàng online giá tốt, hàng chuẩn, ship nhanh");
		System.out.println("Window Title - Tiki: " + driver.getTitle());

		//Close all window except github
		closeAllWindowExceptID(githubID);
		sleepInSec(3);
	}

	@Test
	public void TC_03_TechPanda() {
		driver.get("http://live.techpanda.org/");
		sleepInSec(3);
		
		//Open Mobile page
		driver.findElement(By.xpath("//a[text()='Mobile']")).click();
		sleepInSec(3);
		String windowMobileID = driver.getWindowHandle();
		
		//Select products to compare
		driver.findElement(By.xpath("//a[@title='Sony Xperia']/parent::h2/following-sibling::div//a[text()='Add to Compare']")).click();
		sleepInSec(1);
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='success-msg']//span[text()='The product Sony Xperia has been added to comparison list.']")).isDisplayed());
		
		driver.findElement(By.xpath("//a[@title='Samsung Galaxy']/parent::h2//following-sibling::div//a[text()='Add to Compare']")).click();
		sleepInSec(1);
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='success-msg']//span[text()='The product Samsung Galaxy has been added to comparison list.']")).isDisplayed());
		
		//Click Compare button
		driver.findElement(By.xpath("//button[@title='Compare']")).click();
		sleepInSec(3);
		
		switchToWindowByTitle("Products Comparison List - Magento Commerce");
		System.out.println("Page Title: " + driver.getTitle());
		
		//Close and Switch to Mobile page
		closeAllWindowExceptID(windowMobileID);
		driver.switchTo().window(windowMobileID);
		System.out.println("Page Title: " + driver.getTitle());
		
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}

	public void closeAllWindowExceptID(String windowID) {
		Set<String> allIDs = driver.getWindowHandles();
		for (String id : allIDs) {
			if (!id.equals(windowID)) {
				driver.switchTo().window(id);
				driver.close();
			}
		}
		driver.switchTo().window(windowID);
	}
	public void switchToWindowByID(String windowID) {
		// switch to window except windowID
		Set<String> allIDs = driver.getWindowHandles();
		for (String id : allIDs) {
			if (!id.equals(windowID)) {
				driver.switchTo().window(id);
				sleepInSec(1);
			}
		}
	}

	public void switchToWindowByTitle(String title) {
		Set<String> allIDs = driver.getWindowHandles();
		for (String id : allIDs) {
			driver.switchTo().window(id);
			sleepInSec(1);
			String windowTitle = driver.getTitle();
			if (title.equals(windowTitle)) {
				break;
			}
		}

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
