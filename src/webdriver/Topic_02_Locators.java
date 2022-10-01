package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_02_Locators {
	WebDriver driver;
	String projectPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	
	@BeforeClass
	public void beforeClass() {
		System.setProperty("webdriver.chrome.driver", projectPath + "/browserDrivers/chromedriver");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/register");
	}
	
	@Test
	public void TC_01_ID() {
		driver.findElement(By.id("FirstName")).sendKeys("Felix");
	}
	
	@Test
	public void TC_02_Class() {
		driver.findElement(By.className("male")).click();
	}
	
	
	@Test
	public void TC_03_Name() {
		driver.findElement(By.name("LastName")).sendKeys("Nguyen");
	}
	
	@Test
	public void TC_04_TagName() {
		driver.get("https://demo.nopcommerce.com/search");
		
		System.out.println("Total number of tag name: " + driver.findElements(By.tagName("input")).size());
	}
	
	@Test
	public void TC_05_LinkText() {
		driver.findElement(By.linkText("Books")).click();
	}
	
	@Test
	public void TC_06_PartialLinkText() {
		driver.findElement(By.partialLinkText("vendor account")).click();
	}
	
	@Test
	public void TC_07_Css() {
		driver.get("https://demo.nopcommerce.com/register");
		
		driver.findElement(By.cssSelector("input#FirstName")).sendKeys("Name A");
		
		driver.findElement(By.cssSelector("input[id='LastName']")).sendKeys("Last Name A");
		
		driver.findElement(By.cssSelector("input[name='Email']")).sendKeys("");
	}
	
	@Test
	public void TC_08_XPath() {
driver.get("https://demo.nopcommerce.com/register");
		
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Name A");
		
		driver.findElement(By.xpath("//label[text()='Last name:']/following-sibling::input")).sendKeys("Last Name A");
		
		driver.findElement(By.xpath("//input[@name='Email']")).sendKeys("");
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}
}
