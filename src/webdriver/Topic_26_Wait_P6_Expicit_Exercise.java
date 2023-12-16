package webdriver;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_26_Wait_P6_Expicit_Exercise {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	WebDriverWait explicitWait;

	String photoSaiGon = "SaiGon.jpg";
	String photoElNido = "ElNido.jpg";
	String photoCoron = "Coron.jpg";

	String urlSaiGon = prjPath + File.separator + "uploadFiles" + File.separator + photoSaiGon;
	String urlElNido = prjPath + File.separator + "uploadFiles" + File.separator + photoElNido;
	String urlCoron = prjPath + File.separator + "uploadFiles" + File.separator + photoCoron;

	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		} else {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDriversW/chromedriver.exe");
		}
		driver = new ChromeDriver();

		// Wait for element visible/ invisible
		explicitWait = new WebDriverWait(driver, 30);

		// Wait for element findout
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		// driver.manage().window().maximize();
	}

	public void TC_01_Telerik() {
		driver.get(
				"https://demos.telerik.com/aspnet-ajax/ajaxloadingpanel/functionality/explicit-show-hide/defaultcs.aspx");

		String textToday = driver.findElement(By.cssSelector("span#ctl00_ContentPlaceholder1_Label1")).getText();
		System.out.println(textToday);

		// wait to clickable
		explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='9']//parent::td")));

		// Click
		driver.findElement(By.xpath("//a[text()='9']//parent::td")).click();

		// Wait Ajax Loading
		explicitWait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div[not(@style='display:none;')]/div[@class='raDiv']")));

		// Wait date to be selected
		explicitWait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='9']//parent::td[@class='rcSelected']")));

		// Get text
		explicitWait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.cssSelector("span#ctl00_ContentPlaceholder1_Label1")));
		textToday = driver.findElement(By.cssSelector("span#ctl00_ContentPlaceholder1_Label1")).getText();
		System.out.println(textToday);

		Assert.assertEquals(textToday, "Thursday, November 9, 2023");

	}

	@Test
	public void TC_02_Upload() {
		driver.get("https://gofile.io/uploadFiles");
		// Wait for loading icon when open page
		explicitWait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div#mainContent>div>div>div.spinner-border")));

		// Upload files
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(urlSaiGon + "\n" + urlElNido + "\n" + urlCoron);

		// Wait for loading icon when upload file
		explicitWait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div.mainUploadInitInfo>div>div.spinner-border")));

		// wait for progress bars are invisible
		explicitWait.until(
				ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("div.progress-bar"))));

		// Wait for successful msg
		explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//div[contains(@class,'mainUploadSuccess')]//div[text()='Your files have been successfully uploaded']")));

		// Wait and click Download link
		explicitWait
				.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.mainUploadSuccessLink a.ajaxLink")))
				.click();

		// Wait for table contain uploaded files
		explicitWait.until(
				ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("div#filesContentTableContent")));

		// Verify files download button
		Assert.assertTrue(driver
				.findElement(By.xpath("//span[text()='" + photoSaiGon
						+ "']/parent::a/parent::div/following-sibling::div//button//span[text()='Download']"))
				.isDisplayed());
		Assert.assertTrue(driver
				.findElement(By.xpath("//span[text()='" + photoElNido
						+ "']/parent::a/parent::div/following-sibling::div//button//span[text()='Download']"))
				.isDisplayed());
		Assert.assertTrue(driver
				.findElement(By.xpath("//span[text()='" + photoCoron
						+ "']/parent::a/parent::div/following-sibling::div//button//span[text()='Download']"))
				.isDisplayed());

		// Verify files play button
		Assert.assertTrue(driver
				.findElement(By.xpath("//span[text()='" + photoSaiGon
						+ "']/parent::a/parent::div/following-sibling::div//button[contains(@class,'filesContentOptionPlay')]"))
				.isDisplayed());
		Assert.assertTrue(driver
				.findElement(By.xpath("//span[text()='" + photoElNido
						+ "']/parent::a/parent::div/following-sibling::div//button[contains(@class,'filesContentOptionPlay')]"))
				.isDisplayed());
		Assert.assertTrue(driver
				.findElement(By.xpath("//span[text()='" + photoCoron
						+ "']/parent::a/parent::div/following-sibling::div//button[contains(@class,'filesContentOptionPlay')]"))
				.isDisplayed());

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
