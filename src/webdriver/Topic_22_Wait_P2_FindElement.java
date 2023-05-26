package webdriver;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_22_Wait_P2_FindElement {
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
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg/");
	}

	@Test
	public void TC_01_FindElement() {
		// Case 1: find 1 element
		// WebElement element =
		// driver.findElement(By.xpath("//input[@name='firstname']"));

		// Case 2: find over 1 elements
		// driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Felix");

		// Case 3: find 0 element
		// Loop 0.5s to find element until they are found
		// Throw exception NoSuchElement
		driver.findElement(By.xpath("//div[text()='Tên bạn là gì?']"));
	}

	@Test
	public void TC_02_FindElements() {
		// Case 1: find 1 element
		List<WebElement> elements = driver.findElements(By.xpath("//input[@name='firstname']"));
		System.out.println("Number of elements: " + elements.size());

		elements = driver.findElements(By.cssSelector("input[type='text']"));
		System.out.println("Number of elements: " + elements.size());

		// Case 3: find 0 element
		// Loop 0.5s to find element until they are found
		// Not throw exception
		elements = driver.findElements(By.xpath("//div[text()='Tên bạn là gì?']"));
		System.out.println("Number of elements: " + elements.size());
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
