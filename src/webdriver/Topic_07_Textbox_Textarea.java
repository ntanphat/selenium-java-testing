package webdriver;

import java.security.Key;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_07_Textbox_Textarea {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	@BeforeClass
	public void beforeClass() {
		if(osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		}else {
			System.setProperty("webdriver.chrome.driver", prjPath + "//browserDriversW//chromedriver.exe");
		}
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	}
	
	@Test
	public void TC_01_New_Employee() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Login Admin
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();
		sleepInSec(5);
		
		//Click Add Employee
		driver.findElement(By.xpath("//a[text()='Add Employee']")).click();
		sleepInSec(3);
		
		//Input information
		driver.findElement(By.name("firstName")).sendKeys("Felix");
		driver.findElement(By.name("lastName")).sendKeys("Ng");
		
		Random rand = new Random();
		String employeeID = rand.nextInt(9999) + "";
		
		//Remove Hint text EmployeeID
		WebElement employeeIDTextBox = driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input"));
		if (osName.contains("Mac")) {
			employeeIDTextBox.sendKeys(Keys.chord(Keys.COMMAND, "a"));
		}else {
			employeeIDTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		}
		employeeIDTextBox.sendKeys(Keys.DELETE);
		employeeIDTextBox.sendKeys(employeeID);
		
		//Input information detail
		driver.findElement(By.xpath("//p[text()='Create Login Details']/parent::div//span")).click();
		sleepInSec(1);
		driver.findElement(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input")).sendKeys("Felix"+employeeID);
		driver.findElement(By.xpath("//label[text()='Password']/parent::div/following-sibling::div/input")).sendKeys("1234aaAA!!");
		driver.findElement(By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div/input")).sendKeys("1234aaAA!!");
		
		//Click Save
		driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();
		sleepInSec(8);
		
		//Verify Account information
		Assert.assertEquals(driver.findElement(By.name("firstName")).getAttribute("value"),"Felix");
		Assert.assertEquals(driver.findElement(By.name("lastName")).getAttribute("value"),"Ng");
		Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")).getAttribute("value"),employeeID);
		
		//Click Immigration
		driver.findElement(By.xpath("//a[text()='Immigration']")).click();
		sleepInSec(5);
		
		//Add Immigration information
		driver.findElement(By.xpath("//h6[text()='Assigned Immigration Records']/following-sibling::button")).click();
		String passportNum= "521307389";
		String commandInput = "This is generated data of real people \nof real people";
		driver.findElement(By.xpath("//label[text()='Number']/parent::div/following-sibling::div/input")).sendKeys(passportNum);
		driver.findElement(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div/textarea")).sendKeys(commandInput);
		
		//Click Save Immigration
		driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();
		sleepInSec(8);
		
		//Click Edit
		driver.findElement(By.xpath("//i[contains(@class,'pencil')]")).click();
		sleepInSec(3);
		
		//Verify Immigration Information
		Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Number']/parent::div/following-sibling::div/input")).getAttribute("value"),passportNum);
		Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div/textarea")).getAttribute("value"),commandInput);
		
		//Log Out
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		sleepInSec(3);
		
	}
	
	@Test
	public void TC_02_Verify_Employee() {
		
	}
	
	public void sleepInSec (long timeInSec) {
		try {
			Thread.sleep(timeInSec * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@AfterClass
	public void afterClass() {
		//driver.quit();
	}
}