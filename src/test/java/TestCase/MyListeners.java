package TestCase;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener {

	public void onTestStart(ITestResult result) {
		System.out.println("Test execution is started ...");
	}

	public void onTestSuccess(ITestResult result) {
	System.out.println("Test is running ...");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("Test case is failed ...");
	}

	public void onTestSkipped(ITestResult result) {
		// not implemented
	}

	public void onFinish(ITestContext context) {
		System.out.println("All test case execution is completed");
	}

}
