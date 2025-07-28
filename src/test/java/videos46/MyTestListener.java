package videos46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyTestListener implements ITestListener {
	/*
	 *  onStart(): invoked after test class is instantiated and before execution of any testNG method.
		onTestSuccess(): invoked on the success of a test
		onTestFailure(): invoked on the failure of a test
		onTestSkipped(): invoked when a test is skipped
		onTestFailedButWithinSuccessPercentage(): invoked whenever a method fails but within the defined success percentage
		onFinish(): invoked after all tests of a class are executedThe above-mentioned methods use the parameters ITestContext and ITestResult. 
		The ITestContext is a class that contains information about the test run. 
		The ITestResult is an interface that defines the result of the test.
	 */
	@Override
    public void onStart(ITestContext context) {
        System.out.println("Test Suite Started: " + context.getName());
    }
	@Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
        // Add logic to capture screenshot or log failure details
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test Suite Finished: " + context.getSuite().getName());
    }
}

