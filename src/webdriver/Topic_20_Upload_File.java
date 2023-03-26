package webdriver;

import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_20_Upload_File {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	JavascriptExecutor jsExecutor;

	String photoSaiGon = "SaiGon.jpg";
	String photoElNido = "ElNido.jpg";
	String photoCoron = "Coron.jpg";

	String urlSaiGon = prjPath + File.separator + "uploadFiles" + File.separator + photoSaiGon;
	String urlElNido = prjPath + File.separator + "uploadFiles" + File.separator + photoElNido;
	String urlCoron = prjPath + File.separator + "uploadFiles" + File.separator + photoCoron;

	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.edge.driver", prjPath + "/browserDrivers/msedgedriver");
		} else {
			System.setProperty("webdriver.edge.driver", prjPath + "//browserDriversW//msedgedriver.exe");
		}
		driver = new EdgeDriver();
		jsExecutor = (JavascriptExecutor) driver;
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	// @Test
	public void TC_01_Single_File() {
		driver.get("https://blueimp.github.io/jQuery-File-Upload/");
		sleepInSec(1);
		// WebElement inputFile = driver.findElement(By.xpath("//input[@type='file']"));
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(urlSaiGon);
		sleepInSec(3);
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(urlElNido);
		sleepInSec(3);
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(urlCoron);
		sleepInSec(3);

		// Verify file is loaded
		Assert.assertTrue(
				driver.findElement(By.xpath("//p[@class='name' and text()='" + photoSaiGon + "']")).isDisplayed());
		Assert.assertTrue(
				driver.findElement(By.xpath("//p[@class='name' and text()='" + photoElNido + "']")).isDisplayed());
		Assert.assertTrue(
				driver.findElement(By.xpath("//p[@class='name' and text()='" + photoCoron + "']")).isDisplayed());

		// Click Start Butoon
		List<WebElement> startButtonList = driver.findElements(By.cssSelector("tbody button.start"));
		for (WebElement startButton : startButtonList) {
			startButton.click();
			sleepInSec(5);
		}

		// Verify file is uploaded
		Assert.assertTrue(driver.findElement(By.xpath("//p/a[@title='" + photoSaiGon + "']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//p/a[@title='" + photoElNido + "']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//p/a[@title='" + photoCoron + "']")).isDisplayed());
		// System.out.println("done");

		// Verify Image is uploaded by JS
		Assert.assertTrue(isImageLoaded("//span[@class='preview']/a[@title='" + photoSaiGon + "']/img"));
		Assert.assertTrue(isImageLoaded("//span[@class='preview']/a[@title='" + photoElNido + "']/img"));
		Assert.assertTrue(isImageLoaded("//span[@class='preview']/a[@title='" + photoElNido + "']/img"));
	}

	@Test
	public void TC_02_Multiple_File() {
		driver.get("https://blueimp.github.io/jQuery-File-Upload/");
		sleepInSec(1);
		// WebElement inputFile = driver.findElement(By.xpath("//input[@type='file']"));
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(urlSaiGon + "\n" + urlElNido + "\n" + urlCoron);
		sleepInSec(3);

		// Verify file is loaded
		Assert.assertTrue(
				driver.findElement(By.xpath("//p[@class='name' and text()='" + photoSaiGon + "']")).isDisplayed());
		Assert.assertTrue(
				driver.findElement(By.xpath("//p[@class='name' and text()='" + photoElNido + "']")).isDisplayed());
		Assert.assertTrue(
				driver.findElement(By.xpath("//p[@class='name' and text()='" + photoCoron + "']")).isDisplayed());

		// Click Start Butoon
		List<WebElement> startButtonList = driver.findElements(By.cssSelector("tbody button.start"));
		for (WebElement startButton : startButtonList) {
			startButton.click();
			sleepInSec(5);
		}

		// Verify file is uploaded
		Assert.assertTrue(driver.findElement(By.xpath("//p/a[@title='" + photoSaiGon + "']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//p/a[@title='" + photoElNido + "']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//p/a[@title='" + photoCoron + "']")).isDisplayed());
		// System.out.println("done");

		// Verify Image is uploaded by JS
		Assert.assertTrue(isImageLoaded("//span[@class='preview']/a[@title='" + photoSaiGon + "']/img"));
		Assert.assertTrue(isImageLoaded("//span[@class='preview']/a[@title='" + photoElNido + "']/img"));
		Assert.assertTrue(isImageLoaded("//span[@class='preview']/a[@title='" + photoElNido + "']/img"));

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

	public boolean isImageLoaded(String locator) {
		// var img = $x("//span[@class='preview']/a[@title='ElNido.jpg']/img")[0];
		// img.naturalWidth;
		boolean status = (boolean) jsExecutor.executeScript(
				"return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0",
				getElement(locator));
		return status;
	}

	private WebElement getElement(String locator) {
		return driver.findElement(By.xpath(locator));
	}
}
