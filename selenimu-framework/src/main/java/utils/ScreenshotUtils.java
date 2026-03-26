package utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	
	public static String captureScreenshot(WebDriver driver, String tc_no,String testName) {
		
		String screenshotPath = System.getProperty("user.dir")+"/screenshots/"+testName+"."+tc_no+".png";	
		
		return saveScreenshot(driver,screenshotPath);
	}
	
	public static String captureScreenshot(WebDriver driver,String testName) {
		
		String screenshotPath = System.getProperty("user.dir")+"/screenshots/"+testName+".png";	
		
		return saveScreenshot(driver,screenshotPath);
		
	}
	
	public static String saveScreenshot(WebDriver driver,String path) {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File destination = new File(path);
		
		try {
			FileUtils.copyFile(src, destination);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return path;
	}
}
