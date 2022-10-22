package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_06_WebElement_P2 {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	//Public variables
	By emailTextBox = By.id("mail");
	By ageUnder18Radio = By.cssSelector("#under_18");
	By educationTextArea = By.cssSelector("#edu");
	By nameUser5Text = By.xpath("//h5[text()='Name: User5']");
	By passwordTextBox = By.cssSelector("#disable_password");
	By biographyTextArea = By.cssSelector("#bio");
	By developmentCheckBox = By.cssSelector("#development");
	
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
	
	//@Test
	public void TC_01_Display() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		//Text Box
		if(driver.findElement(emailTextBox).isDisplayed()) {
			driver.findElement(emailTextBox).sendKeys("Selenium WebDriver");
			System.out.println("Email text box is displayed");
		}else {
			System.out.println("Email text box is displayed");
		}

		//Text Area
		if (driver.findElement(educationTextArea).isDisplayed()) {
			driver.findElement(educationTextArea).sendKeys("Selenium Grid");
			System.out.println("Education text area is displayed");
		} else {
			System.out.println("Education text area is not displayed");
		}
		
		//Radio button
		if (driver.findElement(ageUnder18Radio).isDisplayed()) {
			driver.findElement(ageUnder18Radio).click();
			System.out.println("Radio Button Age Under 18 is displayed");
		} else {
			System.out.println("Radio Button Age Under 18 is displayed");
		}
		
		//Text
		if (driver.findElement(nameUser5Text).isDisplayed()) {
			System.out.println("Name User 5 is displayed");
			
		} else {
			System.out.println("Name User 5 is not displayed");
		}
	}
	
	//@Test
	public void TC_02_Enable() {
		driver.get("https://automationfc.github.io/basic-form/index.html");
		
		if (driver.findElement(passwordTextBox).isEnabled()) {
			System.out.println("Password textbox is enabled");
		} else {
			System.out.println("Password textbox is disabled");
		}
		
		if (driver.findElement(biographyTextArea).isEnabled()) {
			System.out.println("Biography TextArea is enabled");
		} else {
			System.out.println("Biography TextArea is disabled");
		}
		
		if (driver.findElement(emailTextBox).isEnabled()) {
			System.out.println("Email Textbox is enabled");
		} else {
			System.out.println("Email Textbox is disabled");
		}
	}
	
	//@Test
	public void TC_03_Selected() {	
		driver.get("https://automationfc.github.io/basic-form/index.html");
		
		//Verify check box is not selected
		Assert.assertFalse(driver.findElement(developmentCheckBox).isSelected());
		Assert.assertFalse(driver.findElement(ageUnder18Radio).isSelected());
		
		//Click button
		driver.findElement(ageUnder18Radio).click();
		driver.findElement(developmentCheckBox).click();
		sleepInSec(2);
		
		//Verify check box is selected
		Assert.assertTrue(driver.findElement(developmentCheckBox).isSelected());
		Assert.assertTrue(driver.findElement(ageUnder18Radio).isSelected());
	}
	
	@Test
	public void TC_04_Form_Login() {
		driver.get("https://login.mailchimp.com/signup/");
		
		driver.findElement(By.cssSelector("#email")).sendKeys("nguyentanphat1304@gmail.com");
		
		By pwTextBox = By.id("new_password");
		By signupButton = By.id("create-account-enabled");
		
		//Click accept Customer setting
		if (driver.findElement(By.cssSelector("div#onetrust-close-btn-container")).isDisplayed()) {
			driver.findElement(By.cssSelector("div#onetrust-close-btn-container")).click();
		}
		
		driver.findElement(pwTextBox).sendKeys("abc");
		driver.findElement(signupButton).click();
		sleepInSec(2);
		
		//Verify lower case
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='lowercase-char completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='uppercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='number-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='special-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='8-char not-completed']")).isDisplayed());
		
		driver.findElement(pwTextBox).clear();
		driver.findElement(pwTextBox).sendKeys("ABC");
		//driver.findElement(signupButton).click();
		sleepInSec(2);
		
		//Verify upper case
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='lowercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='uppercase-char completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='number-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='special-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='8-char not-completed']")).isDisplayed());
		
		driver.findElement(pwTextBox).clear();
		driver.findElement(pwTextBox).sendKeys("123");
		//driver.findElement(signupButton).click();
		sleepInSec(2);
		
		//Verify number
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='lowercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='uppercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='number-char completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='special-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='8-char not-completed']")).isDisplayed());
		
		driver.findElement(pwTextBox).clear();
		driver.findElement(pwTextBox).sendKeys("!@#");
		//driver.findElement(signupButton).click();
		sleepInSec(2);
		
		//Verify special character
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='lowercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='uppercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='number-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='special-char completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='8-char not-completed']")).isDisplayed());
		
		driver.findElement(pwTextBox).clear();
		driver.findElement(pwTextBox).sendKeys("ABCGHJUI");
		//driver.findElement(signupButton).click();
		sleepInSec(2);
		
		//Verify 8 character
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='lowercase-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='uppercase-char completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='number-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='special-char not-completed']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//li[@class='8-char completed']")).isDisplayed());
		
		driver.findElement(pwTextBox).clear();
		driver.findElement(pwTextBox).sendKeys("1234aaAA!@");
		//driver.findElement(signupButton).click();
		sleepInSec(2);
		
		//Verify full data
		Assert.assertFalse(driver.findElement(By.xpath("//li[@class='lowercase-char completed']")).isDisplayed());
		Assert.assertFalse(driver.findElement(By.xpath("//li[@class='uppercase-char completed']")).isDisplayed());
		Assert.assertFalse(driver.findElement(By.xpath("//li[@class='number-char completed']")).isDisplayed());
		Assert.assertFalse(driver.findElement(By.xpath("//li[@class='special-char completed']")).isDisplayed());
		Assert.assertFalse(driver.findElement(By.xpath("//li[@class='8-char completed']")).isDisplayed());
		
		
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
