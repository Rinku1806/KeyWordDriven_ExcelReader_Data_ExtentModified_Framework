package testcases;

import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import util.Xls_Reader;

public class StoreEntryTest extends testbase.BaseTest {

	@Test
	public void VerifySignInButtonPresence(ITestContext context) throws InterruptedException {
		ExtentTest test = (ExtentTest) context.getAttribute("test");		
		test.log(Status.INFO, "Starting Test " + context.getCurrentXmlTest().getName());
		test.log(Status.INFO, "Data " + xlPara.toString());
		ds.setReport(test);
		ds.log("Starting to create a portfolio");
		Xls_Reader xls = new Xls_Reader(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testcases\\Testcases.xlsx");
		ds.executeTest(xls, "TestCases", "VerifySignInButtonPresence");// pass the data

	}

	@Test
	public void VerifyStoreEntryTitle(ITestContext context) throws InterruptedException {
		
		ExtentTest test = (ExtentTest) context.getAttribute("test");		
		test.log(Status.INFO, "Starting Test " + context.getCurrentXmlTest().getName());
		test.log(Status.INFO, "Data " + xlPara.toString());
		ds.setReport(test);
		ds.log("Starting to create a portfolio");
		Xls_Reader xls = new Xls_Reader(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testcases\\Testcases.xlsx");
		ds.executeTest(xls, "TestCases", "VerifyStoreEntryTitle");// pass the data

	}

	@Test
	public void Verifylogin(ITestContext context) throws InterruptedException {
		ExtentTest test = (ExtentTest) context.getAttribute("test");		
		test.log(Status.INFO, "Starting Test " + context.getCurrentXmlTest().getName());
		test.log(Status.INFO, "Data " + xlPara.toString());
		ds.setReport(test);
		ds.log("Starting to create a portfolio");
		Xls_Reader xls = new Xls_Reader(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testcases\\Testcases.xlsx");
		ds.executeTest(xls, "TestCases", "Verifylogin");// pass the data

	}

}
