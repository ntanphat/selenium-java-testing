package webdriver;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_07_Web_Browser {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	@BeforeClass
	public void beforeClass() {
		if (osName.contains("mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		}
		else {
			System.setProperty("webdriver.chrome.driver", prjPath + "//browserDrivers//chromedriver");
		}
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();	
	}
	
	@Test
	public void TC_01(){
		//Attach Java document.
		//Window has 2 more tabs, close the current tab.
		driver.close();
		
		//Close Window
		driver.quit();
		
		//Create new Variable to store and use later
		WebElement emailTextBox = driver.findElement(By.xpath(""));
		emailTextBox.clear();
		emailTextBox.sendKeys("");
		
		//Not create new variable -> use one time
		driver.findElement(By.xpath("")).click();
		
		//Find list elements
		List<WebElement> checkboxes = driver.findElements(By.xpath(""));
		
		//Open URL
		driver.get("www.google.com");
		
		//get current URL
		driver.getCurrentUrl();
		Assert.assertEquals(driver.getCurrentUrl(), "www.google.com");
		
		//Get page source
		driver.getPageSource();
		
		//get page title
		driver.getTitle();
		
		//get id of all window tab
		String windowID = driver.getWindowHandle();
		Set<String> listID =  driver.getWindowHandles();
		
		//Cookie vs. Cache
		Options opt = driver.manage();
		opt.logs();
		
		//Waiting time for loading page
		Timeouts time = opt.timeouts();
		time.implicitlyWait(5, TimeUnit.MILLISECONDS);
		
		//Waiting time for script executing
		time.setScriptTimeout(10, TimeUnit.MICROSECONDS);
		
		//Maximize and Full screen window
		Window win = opt.window();
		opt.window().maximize();
		win.fullscreen();
		win.getPosition();
		win.getPosition();
		
		Navigation nav = driver.navigate();
		nav.back();
		nav.refresh();
		nav.forward();
		nav.to("www.facebook.com");
		
		TargetLocator target = driver.switchTo();
		target.alert();
		target.frame("");
		target.window("");
	}
}
