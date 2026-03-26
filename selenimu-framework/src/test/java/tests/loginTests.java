package tests;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.baseTest;
import constants.AppConstants;
import dataproviders.TestDataProvider;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.ScreenshotUtils;

//@Listeners(listeners.TestListener.class)
public class loginTests extends baseTest {
	
//	@Test(priority=0)
//	public void getTitle() {
//		String title = driver.getTitle();
//		Assert.assertEquals(title, "Swag Labs");
//	}
//	
//	@Test(priority=1)
//	public void Login() throws InterruptedException {
//		LoginPage lp = new LoginPage(driver);
//		boolean status=lp.loginWithCredientials("standard_user","secret_sauce");
////		Assert.assertTrue(status, lp.getErrorMessage());
//		if(!status) {
//			Assert.fail(lp.getErrorMessage());
//		}
//		Thread.sleep(3000);
//		driver.navigate().back();
//	}
//	
//	@Test(priority=2)
//	public void lockedUserLogin() {
//		LoginPage lp = new LoginPage(driver);
//		boolean status=lp.loginWithCredientials("locked_out_user","secret_sauce");
//		Assert.assertFalse(status, "Locked user should not be able to login");
//
//		Assert.assertTrue(lp.isErrorDisplayed(),
//		            "Error message should be displayed for locked user");
//
//	    Assert.assertTrue(lp.getErrorMessage().contains("locked out"),
//		            "Expected locked out error message not displayed");
//	    
//	}
//	
//	@Test(priority=3)
//	public void invalidCreds() {
//		LoginPage lp = new LoginPage(driver);
//		boolean status=lp.loginWithCredientials("anil_marturi","secret_sauce");
//		Assert.assertFalse(status,"with invalid creds should not be able to login");
//		Assert.assertTrue(lp.getErrorMessage().contains("Username and password do not match"), "Username and password do not match error message not displayed instead "+lp.getErrorMessage()+" is displayed");	
//	}
//	
//	@Test(priority=4)
//	public void emptyUsername() {
//		LoginPage lp = new LoginPage(driver);
//		lp.refreshh();
//		boolean status=lp.loginWithCredientials("","secret_sauce");
//		Assert.assertFalse(status,"With empty username should not be able to login");
//		Assert.assertTrue(lp.getErrorMessage().contains("Username is required"), "Username required error message not displayed instead"+lp.getErrorMessage()+" is displayed");
//	}
//	
//	@Test(priority=5)
//	public void emptyPassword() {
//		LoginPage lp = new LoginPage(driver);
//		lp.refreshh();
//		boolean status=lp.loginWithCredientials("standard_user","");
//		Assert.assertFalse(status,"With empty passwordx should not be able to login");
//		Assert.assertTrue(lp.getErrorMessage().contains("Password is required"), "Password required error message not displayed instead"+lp.getErrorMessage()+" is displayed");
//	}
//	
//	@Test
//	public void getExcelData() throws IOException {
//		ExcelUtils eu = new ExcelUtils(AppConstants.TestData_Path,AppConstants.login_sheet);
//		int rows = eu.getRowCount();
//		int columns = eu.getColumnCount();
////		System.out.println(rows);
////		System.out.println(eu.getCellData(1,1));
//		for(int i=1;i<=rows;i++) {
//			for(int j=0;j<columns;j++) {
//				System.out.print(eu.getCellData(i,j)+"|");
//			}
//			System.out.println();
//		}
//		eu.closeWorkbook();
//	}
	
	
	@Test(dataProvider = "loginData",dataProviderClass=TestDataProvider.class,retryAnalyzer = retry.RetryAnalyzer.class)
	public void printData(String testcase,String username,String password,String expectedResults) throws InterruptedException {
		
		System.out.println(testcase+"|" +username+"|" +password+"|" +expectedResults+"|" );
		
		LoginPage lp = new LoginPage(driver);
		driver.navigate().refresh();
		Thread.sleep(2000);
		boolean status=lp.loginWithCredientials(username,password);
//		Assert.assertTrue(status, lp.getErrorMessage());
		if(!status) {
			String path =ScreenshotUtils.captureScreenshot(driver,testcase, "loginTest");
//			System.out.println(path);
			Assert.fail(lp.getErrorMessage());
		}else if(status) {
			Thread.sleep(3000);
			driver.navigate().back();
		}		
	}	
		
}
