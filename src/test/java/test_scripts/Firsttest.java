package test_scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Firsttest {


@Test
public void loginTest() {
	 

	WebDriver driver = new ChromeDriver();
	driver.get("http://automationbykrishna.com/");
	driver.manage().window().maximize();
	
	String title = driver.getTitle();
	System.out.println(title);
}
}
