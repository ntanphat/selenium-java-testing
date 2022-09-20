package webdriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Topic_04_05_Xpath {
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
	public void TC01_VerifyEmtyData() {
		driver.get("https://alada.vn/tai-khoan/dang-ky.html");	
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtFirstname-error']")).getText(), "Vui lòng nhập họ tên");
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtEmail-error']")).getText(), "Vui lòng nhập email");
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtCEmail-error']")).getText(), "Vui lòng nhập lại địa chỉ email");
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtPassword-error']")).getText(), "Vui lòng nhập mật khẩu");
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtCPassword-error']")).getText(), "Vui lòng nhập lại mật khẩu");
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtPhone-error']")).getText(), "Vui lòng nhập số điện thoại.");
	}
	
	@Test
	public void TC02_VerifyInvalidEmail() {
		driver.get("https://alada.vn/tai-khoan/dang-ky.html");	
		
		driver.findElement(By.xpath("//input[@id='txtFirstname']")).sendKeys("Felix Nguyen");
		driver.findElement(By.xpath("//input[@id='txtEmail']")).sendKeys("felix@nguyen@com");
		driver.findElement(By.xpath("//input[@id='txtCEmail']")).sendKeys("felix@nguyen@com");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtCPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtPhone']")).sendKeys("0987654321");
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtEmail-error']")).getText(), "Vui lòng nhập email hợp lệ");
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtCEmail-error']")).getText(), "Email nhập lại không đúng");
	}
	
	@Test
	public void TC03_VerifyIncorrectConfirmEmail() {
		driver.get("https://alada.vn/tai-khoan/dang-ky.html");	
		
		driver.findElement(By.xpath("//input[@id='txtFirstname']")).sendKeys("Felix Nguyen");
		driver.findElement(By.xpath("//input[@id='txtEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtCEmail']")).sendKeys("felix@nguyen1.com");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtCPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtPhone']")).sendKeys("0987654321");
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtCEmail-error']")).getText(), "Email nhập lại không đúng");
	}
	
	@Test
	public void TC04_VerifyInvalidPassword() {
		driver.get("https://alada.vn/tai-khoan/dang-ky.html");	
		
		driver.findElement(By.xpath("//input[@id='txtFirstname']")).sendKeys("Felix Nguyen");
		driver.findElement(By.xpath("//input[@id='txtEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtCEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("1234a");
		driver.findElement(By.xpath("//input[@id='txtCPassword']")).sendKeys("1234a");
		driver.findElement(By.xpath("//input[@id='txtPhone']")).sendKeys("0987654321");
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtPassword-error']")).getText(), "Mật khẩu phải có ít nhất 6 ký tự");
	}
	
	@Test
	public void TC05_VerifyIncorrectConfirmPassword() {
		driver.get("https://alada.vn/tai-khoan/dang-ky.html");	
		
		driver.findElement(By.xpath("//input[@id='txtFirstname']")).sendKeys("Felix Nguyen");
		driver.findElement(By.xpath("//input[@id='txtEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtCEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtCPassword']")).sendKeys("1234aaBB");
		driver.findElement(By.xpath("//input[@id='txtPhone']")).sendKeys("0987654321");
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtCPassword-error']")).getText(), "Mật khẩu bạn nhập không khớp");
	}
	
	@Test
	public void TC06_VerifyInvalidPhoneNumber() {
		driver.get("https://alada.vn/tai-khoan/dang-ky.html");	
		
		driver.findElement(By.xpath("//input[@id='txtFirstname']")).sendKeys("Felix Nguyen");
		driver.findElement(By.xpath("//input[@id='txtEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtCEmail']")).sendKeys("felix@nguyen.com");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtCPassword']")).sendKeys("1234aaAA");
		driver.findElement(By.xpath("//input[@id='txtPhone']")).sendKeys("098765432");
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtPhone-error']")).getText(), "Số điện thoại phải từ 10-11 số.");
		
		driver.findElement(By.xpath("//input[@id='txtPhone']")).clear();
		driver.findElement(By.xpath("//input[@id='txtPhone']")).sendKeys("1234567890");
		
		driver.findElement(By.xpath("//form[@id='frmLogin']//button[text()='ĐĂNG KÝ']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//label[@id='txtPhone-error']")).getText(), "Số điện thoại bắt đầu bằng: 09 - 03 - 012 - 016 - 018 - 019 - 088 - 03 - 05 - 07 - 08");
		
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}
}
