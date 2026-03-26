package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	
	By username = By.xpath("//input[@id='user-name']");
	By password = By.xpath("//input[@id='password']");
	By loginButton = By.xpath("//input[@id='login-button']");
	By errorMessage = By.xpath("//h3[@data-test='error']");
	
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	public boolean loginWithCredientials(String uname,String pass) {
		sendKeys(username,uname);
		sendKeys(password,pass);
		click(loginButton);
		
		return isLoginSuccessful();

	}
	
	public boolean isLoginSuccessful() {
		return getCurrentUrl().contains("inventory");
	}
	
	public String getErrorMessage() {
		return getText(errorMessage);
	}
	
	public boolean isErrorDisplayed() {
		return isDisplayed(errorMessage);
	}
	
	public void clearbutton() {
		clear(username);
		clear(password);
	}
	
	public void refreshh() {
		refresh();
	}
}
