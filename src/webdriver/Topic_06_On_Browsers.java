package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Topic_06_On_Browsers {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	
	
	@Test
	public void TC01_Chrome() {
		//System.out.print(osName);
		if(osName.contains("Mac")) {
			//System.out.print(osName);
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		}
		else{
			System.setProperty("webdriver.chrome.driver", prjPath + "//browserDrivers//chromedriver.exe");
		}
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com.vn/");
		driver.quit();
	}
	
	@Test
	public void TC02_Firefox() {
		if(osName.contains("Mac")) {
			System.setProperty("webdriver.gecko.driver", prjPath + "/browserDrivers/geckodriver");
		}else
		{
			System.setProperty("webdriver.gecko.driver", prjPath + "//browserDrivers//geckodriver.exe");
		}
		driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com.vn/");
		driver.quit();
	}
	
	@Test
	public void TC03_Edge() {
		if(osName.contains("Mac")) {
			System.setProperty("webdriver.edge.driver", prjPath + "/browserDrivers/msedgedriver");
		}else
		{
			System.setProperty("webdriver.edge.driver", prjPath + "//browserDrivers//msedgedriver.exe");
		}
		driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com.vn/");
		driver.quit();
	}
}
