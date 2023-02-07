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

public class Topic_16_Popup_Part_3_Random_Popup {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	String emailAdd = "testemail" + getRandomNumber() + "@gmail.com";
	//String emailAdd = "";//"testemail" + new Random().nextInt(999999) + "@gmail.com";
	
	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		} else {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDriversW/chromedriver.exe");
		}
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	
	//@Test
	public void TC_01_Popup_In_DOM_JavaCodeGeeks() {
		driver.get("https://www.javacodegeeks.com/");
		sleepInSec(15);
		By lePopup = By.cssSelector("div#lepopup-popup-123>div:not([style^='display:none'])");
		//System.out.println(emailAdd);
		if(driver.findElement(lePopup).isDisplayed()) {
			driver.findElement(By.xpath("//div[@class='lepopup-input']/input[@type='email']")).sendKeys(emailAdd);
			driver.findElement(By.cssSelector("a.lepopup-button>span")).click();
			sleepInSec(5);
			
			//Verify text on popup after submiting email
			Assert.assertEquals(driver.findElement(By.cssSelector("div.lepopup-element-html-content>h4")).getText(),"Thank you!");
			Assert.assertTrue(driver.findElement(By.cssSelector("div.lepopup-element-html-content>p")).getText().contains("Your sign-up request was successful"));
			
			//Close popup after 5s
			sleepInSec(5);
		}
		
		//Search Article
		String articleName = "Agile Testing Explained";
		driver.findElement(By.cssSelector("input#s")).sendKeys(articleName);
		driver.findElement(By.cssSelector("button.search-button")).click();
		sleepInSec(5);
		Assert.assertEquals(driver.findElement(By.cssSelector("div.post-listing>article:first-child>h2>a")).getText(), articleName);
		
	}
	
	@Test
	public void TC_02_Popup_Not_In_DOM() {
		driver.get("https://dehieu.vn/");
		sleepInSec(10);
		
		By popup = By.cssSelector("div.popup-content");
		//If element is not in DOM, use list to contains list element, check size of list to verify isDisplay or not
		//If element is not found, findelements apply iplicite wait to find element again
		//If is displayed
		if (driver.findElements(popup).size() > 0 && driver.findElements(popup).get(0).isDisplayed()) {
			driver.findElement(By.cssSelector("input#popup-name")).sendKeys("Felix Ng");
			driver.findElement(By.cssSelector("input#popup-email")).sendKeys("testervn@gmail.com");
			driver.findElement(By.cssSelector("input#popup-phone")).sendKeys("0987654321");
			driver.findElement(By.cssSelector("button#close-popup")).click();
		} else {
			driver.findElement(By.xpath("//a[text()='Tất cả khóa học']")).click();
			sleepInSec(5);
			
			String coachName = "Khóa học Thiết kế và Thi công Hệ thống BMS";
			driver.findElement(By.cssSelector("input#search-courses")).sendKeys(coachName);
			driver.findElement(By.cssSelector("button#search-course-button")).click();
			sleepInSec(3);
			
			Assert.assertEquals(driver.findElements(By.cssSelector("div.course")).size(), 1);
			Assert.assertEquals(driver.findElement(By.cssSelector("div.course-content>h4")).getText(), coachName);
		}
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
	
	public int getRandomNumber() {
		return new Random().nextInt(99999);
	}
}
