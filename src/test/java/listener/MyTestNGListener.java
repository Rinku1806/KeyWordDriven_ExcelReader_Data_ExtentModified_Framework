package listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import reports.ExtentManager;

public class MyTestNGListener implements ITestListener {
	
	

	private static ExtentReports extent = ExtentManager.getInstance();
	// private ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	public void onTestStart(ITestResult result) {
		ExtentTest extentTest = ExtentManager.getInstance().createTest(result.getMethod().getMethodName());
		ExtentManager.setTest(extentTest);
		result.getTestContext().setAttribute("test", extentTest);
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("***************************Test Failed" + result.getName());
		//System.out.println(result.getThrowable().getMessage());
		ExtentTest test = (ExtentTest) result.getTestContext().getAttribute("test");		
		test.log(Status.FAIL, result.getThrowable().getMessage());		
	}

	public void onTestSuccess(ITestResult result) {
		// System.out.println("***************************Test Passed " +
		// result.getName());
		ExtentTest test = (ExtentTest) result.getTestContext().getAttribute("test");
		test.log(Status.PASS, result.getName() + " -  Test Passed");

	}

	public void onTestSkipped(ITestResult result) {
		// System.out.println("***************************Test Skipped " +
		// result.getName());
		ExtentTest test = (ExtentTest) result.getTestContext().getAttribute("test");
		test.log(Status.SKIP, result.getName() + " -  Test Skipped");
	}

	public void onFinish(ITestContext context) {
		System.out.println("it came to flush");
		extent.flush();
	}

}
