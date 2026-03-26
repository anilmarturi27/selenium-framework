package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
	private int retryCount = 0;
	private int maxRetryCount = 2;
	
	@Override
	public boolean retry(ITestResult result) {
		
		if(retryCount < maxRetryCount) {
			retryCount++;
			System.out.println("Retrying the test: "+ result.getName()+" | "+ " retry count is : "+retryCount);
			return true;
		}
		return false;
	}
}
