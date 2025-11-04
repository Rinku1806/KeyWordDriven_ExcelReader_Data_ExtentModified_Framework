package testcases;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import reports.ExtentManager;
import util.Xls_Reader;

//import utilities.DataUtil;

public class HomePageTest extends testbase.BaseTest {

	@Test
	public void VerifyHomePageTitle(ITestContext context) throws InterruptedException {

		ExtentTest test = (ExtentTest) context.getAttribute("test");		
		test.log(Status.INFO, "Starting Test " + context.getCurrentXmlTest().getName());
		test.log(Status.INFO, "Data " + xlPara.toString());
		ds.setReport(test);		
		ds.log("Starting to create a portfolio");
		Xls_Reader xls = new Xls_Reader(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testcases\\Testcases.xlsx");
		ds.executeTest(xls, "TestCases", "VerifyHomePageTitle");// pass the data

		

	}

}
