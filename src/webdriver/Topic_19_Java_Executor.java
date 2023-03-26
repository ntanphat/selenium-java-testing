package webdriver;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_19_Java_Executor {
	WebDriver driver;
	String prjPath = System.getProperty("user.dir");
	String osName = System.getProperty("os.name");
	JavascriptExecutor jsExecutor;
	Random rand = new Random();

	@BeforeClass
	public void beforeClass() {
		if (osName.contains("Mac")) {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDrivers/chromedriver");
		} else {
			System.setProperty("webdriver.chrome.driver", prjPath + "/browserDriversW/chromedriver.exe");
		}
		driver = new ChromeDriver();
		jsExecutor = (JavascriptExecutor) driver;
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.manage().timeouts().setScriptTimeout(20, TimeUnit.SECONDS);
	}

	//@Test
	public void TC_01_TechPanda() {
		String employeeEmail = "testing" + rand.nextInt(9999) + "@hotmail.com";
		navigateToUrlByJS("http://live.techpanda.org/");
		sleepInSec(3);

		String homePageDomain = (String) executeForBrowser("return document.domain;");
		Assert.assertEquals(homePageDomain, "live.techpanda.org");

		Assert.assertEquals(executeForBrowser("return document.URL;"), "http://live.techpanda.org/");

		// Click button Mobile
		hightlightElement("//a[text()='Mobile']");
		clickToElementByJS("//a[text()='Mobile']"); // xpath
		sleepInSec(2);

		// Click Add to cart
		hightlightElement(
				"//a[text()='Samsung Galaxy']/parent::h2/following-sibling::div[@class='actions']//span[text()='Add to Cart']");
		
		clickToElementByJS(
				"//a[text()='Samsung Galaxy']/parent::h2/following-sibling::div[@class='actions']//span[text()='Add to Cart']");
		sleepInSec(2);

		// Verify msg
		Assert.assertTrue(getInnerText().contains("Samsung Galaxy was added to your shopping cart."));
		Assert.assertTrue(areExpectedTextInInnerText("Samsung Galaxy was added to your shopping cart."));

		// Click Customer Service
		hightlightElement("//a[text()='Customer Service']");
		clickToElementByJS("//a[text()='Customer Service']");

		// Verify
		Assert.assertEquals(executeForBrowser("return document.title;"), "Customer Service");

		// Send mail
		scrollToElementOnDown("//input[@id='newsletter']");
		sleepInSec(2);
		hightlightElement("//input[@id='newsletter']");
		sendkeyToElementByJS("//input[@id='newsletter']", employeeEmail);
		clickToElementByJS("//button[@title='Subscribe']");
		sleepInSec(3);

		// Verify msg
		Assert.assertTrue(getInnerText().contains("Thank you for your subscription."));
	
		//Navigate
		navigateToUrlByJS("https://demo.guru99.com/v4/");
		Assert.assertEquals(executeForBrowser("return document.domain;"), "demo.guru99.com");
		
	}

	@Test
	public void TC_02_Rode() {
		driver.get("https://warranty.rode.com/");
		sleepInSec(3);
		
		driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();
		
		//var agu = $x("//input[@id='firstname']")[0];
		//agu.validationMessage;
		Assert.assertEquals(getElementValidationMessage("//input[@id='firstname']"), "Vui lòng điền vào trường này.");
		
		getElement("//input[@id='firstname']").sendKeys("Felix");
		driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();
		Assert.assertEquals(getElementValidationMessage("//input[@id='surname']"), "Vui lòng điền vào trường này.");
		
		getElement("//input[@id='surname']").sendKeys("Nguyen");
		driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();
		Assert.assertEquals(getElementValidationMessage("//input[@id='email']"), "Vui lòng điền vào trường này.");
		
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

	public Object executeForBrowser(String javaScript) {
		return jsExecutor.executeScript(javaScript);
	}

	public String getInnerText() {
		return (String) jsExecutor.executeScript("return document.documentElement.innerText;");
	}

	public boolean areExpectedTextInInnerText(String textExpected) {
		String textActual = (String) jsExecutor
				.executeScript("return document.documentElement.innerText.match('" + textExpected + "')[0];");
		return textActual.equals(textExpected);
	}

	public void scrollToBottomPage() {
		jsExecutor.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}

	public void navigateToUrlByJS(String url) {
		jsExecutor.executeScript("window.location = '" + url + "'");
	}

	public void hightlightElement(String locator) {
		WebElement element = getElement(locator);
		String originalStyle = element.getAttribute("style");
		jsExecutor.executeScript("arguments[0].setAttribute('style', arguments[1])", element,
				"border: 2px solid red; border-style: dashed;");
		sleepInSec(1);
		jsExecutor.executeScript("arguments[0].setAttribute('style', arguments[1])", element, originalStyle);
	}

	public void clickToElementByJS(String locator) {
		jsExecutor.executeScript("arguments[0].click();", getElement(locator));
	}

	public void scrollToElementOnTop(String locator) {
		jsExecutor.executeScript("arguments[0].scrollIntoView(true);", getElement(locator));
	}

	public void scrollToElementOnDown(String locator) {
		jsExecutor.executeScript("arguments[0].scrollIntoView(false);", getElement(locator));
	}

	public void sendkeyToElementByJS(String locator, String value) {
		jsExecutor.executeScript("arguments[0].setAttribute('value', '" + value + "')", getElement(locator));
	}

	public void removeAttributeInDOM(String locator, String attributeRemove) {
		jsExecutor.executeScript("arguments[0].removeAttribute('" + attributeRemove + "');", getElement(locator));
	}

	public String getElementValidationMessage(String locator) {
		return (String) jsExecutor.executeScript("return arguments[0].validationMessage;", getElement(locator));
	}

	public boolean isImageLoaded(String locator) {
		boolean status = (boolean) jsExecutor.executeScript(
				"return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0",
				getElement(locator));
		return status;
	}

	public WebElement getElement(String locator) {
		return driver.findElement(By.xpath(locator));
	}
}
