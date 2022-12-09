package webdriver;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_10_Button_Radio_CheckBox {
	WebDriver driver;
	WebDriverWait explicitWait;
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
		explicitWait = new WebDriverWait(driver, 30);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	
	//@Test
	public void TC_01_Button() {
		driver.get("https://www.fahasa.com/customer/account/create");
		//Click Login tab
		driver.findElement(By.cssSelector("li.popup-login-tab-login")).click();
		
		//Verify login button is disabled
		WebElement loginButton = driver.findElement(By.cssSelector("button.fhs-btn-login"));
		Assert.assertFalse(loginButton.isEnabled());
		//Verify back ground color is gray
		String loginButtonColor = loginButton.getCssValue("background-image");
		//System.out.println(loginButtonColor);
		Assert.assertTrue(loginButtonColor.contains("rgb(224, 224, 224)"));
		//Input Username and Password
		driver.findElement(By.cssSelector("input#login_username")).sendKeys("0987654321");
		driver.findElement(By.cssSelector("input#login_password")).sendKeys("1234aaAA");
		sleepInSec(2);
		//Verify button is enabled
		Assert.assertTrue(loginButton.isEnabled());
		//Verify Login button color is red
		Color loginButtonBackgroundColor = Color.fromString(loginButton.getCssValue("background-color"));
		Assert.assertEquals(loginButtonBackgroundColor.asHex().toUpperCase(), "#C92127");
		
	}
	
	//@Test
	public void TC_02_Default_CheckBox_Radio() {
		driver.get("https://automationfc.github.io/multiple-fields/");
		//select 1 check box
		driver.findElement(By.xpath("//label[contains(text(),'Gallstones')]/preceding-sibling::input")).click();
		//select 1 radio
		driver.findElement(By.xpath("//label[contains(text(),\"I don't drink\")]/preceding-sibling::input")).click();
		//verify radio button and check box are selected
		Assert.assertTrue(driver.findElement(By.xpath("//label[contains(text(),'Gallstones')]/preceding-sibling::input")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//label[contains(text(),\"I don't drink\")]/preceding-sibling::input")).isSelected());
		
		//Buton is changed status after selecting again
		driver.findElement(By.xpath("//label[contains(text(),'Gallstones')]/preceding-sibling::input")).click();
		Assert.assertFalse(driver.findElement(By.xpath("//label[contains(text(),'Gallstones')]/preceding-sibling::input")).isSelected());
		
		//Radio is not changed status after selecting again
		driver.findElement(By.xpath("//label[contains(text(),\"I don't drink\")]/preceding-sibling::input")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//label[contains(text(),\"I don't drink\")]/preceding-sibling::input")).isSelected());
	}
	
	//@Test
	public void TC_03_Default_CheckBox_Multiple() {
		driver.get("https://automationfc.github.io/multiple-fields/");
		List<WebElement> allCheckBoxes = driver.findElements(By.cssSelector("input.form-checkbox"));
		/*
		//Select all checkboxes
		for (WebElement checkbox : allCheckBoxes) {
			checkbox.click();
			sleepInSec(1);
		}
		
		//Verify all checkboxes is selected
		for (WebElement checkbox : allCheckBoxes) {
			Assert.assertTrue(checkbox.isSelected());
		}
		*/
		
		//Select check box by text
		for (WebElement checkbox : allCheckBoxes) {
			if(checkbox.getAttribute("value").equals("Cancer")) {
				checkbox.click();
				sleepInSec(1);
			}
		}
		
		//Verify selected check box
		for (WebElement checkbox : allCheckBoxes) {
			if(checkbox.getAttribute("value").equals("Cancer")) {
				Assert.assertTrue(checkbox.isSelected());
			}
		}
	}
	
	@Test
	public void TC_04_Default_CheckBox() {
		driver.get("https://demos.telerik.com/kendo-ui/checkbox/index");
		sleepInSec(3);
		//Select Check box if is not selected
		if(!driver.findElement(By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::input")).isSelected()) {
			driver.findElement(By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::input")).click();
		}
		//Verify Check box is selected
		Assert.assertTrue(driver.findElement(By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::input")).isSelected());
		//Un Select Check box if is selected
		if(driver.findElement(By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::input")).isSelected()) {
			driver.findElement(By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::input")).click();
		}
		//Verify Check box is un selected
		Assert.assertFalse(driver.findElement(By.xpath("//label[text()='Dual-zone air conditioning']/preceding-sibling::input")).isSelected());
	}
	
	@AfterClass
	public void afterClass() {
		driver.close();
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
