package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	public BasePage(WebDriver driver){
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public WebElement WaitForElement(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));	
	}
	
	public WebElement WaitForElementClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public void click(By locator) {
		WebElement element = WaitForElementClickable(locator);
		element.click();
	}
	
	public void sendKeys(By locator,String keys) {
		WebElement element = WaitForElement(locator);
		element.clear();
		element.click();
		
		element.sendKeys(keys);
	}
	
	public String getTitle() {
		return driver.getTitle();
	}
	
	public String getText(By locator) {
		WebElement element = WaitForElement(locator);
		return element.getText();
	}
	
	public boolean isDisplayed(By locator) {
		try {
			WebElement element = WaitForElement(locator);
			return element.isDisplayed();
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
	
	public void hardWait(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void selectDropdownByText(By locator,String text) {
		WebElement element = WaitForElement(locator);
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}
	
	public void clear(By locator) {
		WebElement element = WaitForElement(locator);
		element.click();
	    element.sendKeys(Keys.CONTROL + "a");
	    element.sendKeys(Keys.DELETE);
	}
	
	public void refresh() {
		driver.navigate().refresh();
	}
}
