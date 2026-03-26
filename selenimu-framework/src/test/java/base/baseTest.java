package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class baseTest {
	protected static WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	
//	@AfterClass 
//	public void tearDown() {
//		if(driver != null) {
//			driver.quit();
//		}	
//	}
	
	public static WebDriver getDriver() {
		return driver;
	}
}
