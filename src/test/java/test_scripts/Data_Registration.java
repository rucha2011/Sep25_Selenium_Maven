package test_scripts;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Registration {
	WebDriver driver;

	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.get("http://automationbykrishna.com/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.id("registration2")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("unameSignin")));
	}

	@Test(dataProvider = "getLoginTestData")
	public void start(String uname, String password, String expectedMessage) {

		WebElement usernameInput = driver.findElement(By.id("unameSignin"));
		usernameInput.clear();
		usernameInput.sendKeys(uname);

		WebElement passwordInput = driver.findElement(By.id("pwdSignin"));
		passwordInput.clear();
		passwordInput.sendKeys(password);

		driver.findElement(By.id("btnsubmitdetails")).click();

		Alert alert = driver.switchTo().alert();
		String alertText = alert.getText();
		alert.accept();

		Assert.assertEquals(alertText, expectedMessage);
	}
	@AfterClass
    public void teardown() {
        driver.quit(); // closes browser once after all data sets
    }

	@DataProvider
	public Object[][] getLoginTestData() {
		Object[][] data = new Object[2][3];
		data[0][0] = "mkanani";
		data[0][1] = "mkanani12345";
		data[0][2] = "Success!";

		data[1][0] = "kkanani";
		data[1][1] = "k@123";
		data[1][2] = "Failed! please enter strong password";

		return data;
	}

}
