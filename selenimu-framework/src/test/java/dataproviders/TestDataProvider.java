package dataproviders;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import constants.AppConstants;
import utils.ExcelUtils;

public class TestDataProvider {
	
	@DataProvider(name="loginData")
	public Object[][] getLoginData() throws IOException{
		ExcelUtils eu = new ExcelUtils(AppConstants.TestData_Path,AppConstants.login_sheet);
		
		int rows = eu.getRowCount();
		int columns = eu.getColumnCount();
		
		Object[][] data = new Object[rows][columns];
		
		for(int i=1;i<=rows;i++) {
			for(int j=0;j< columns;j++) {
				data[i-1][j] = eu.getCellData(i, j);
			}
		}
		eu.closeWorkbook();
		
		return data;
	}
}
