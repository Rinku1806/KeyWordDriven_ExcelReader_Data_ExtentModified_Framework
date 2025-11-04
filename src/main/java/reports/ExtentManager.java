package reports;

import java.io.File;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	static ExtentReports reports;
	public static String screenshotFolderPath;

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	public static String ForLatest;
	
	public synchronized static ExtentReports getInstance() {
		if (extent == null) {
			extent = new ExtentReports();
			Date d = new Date();
			ForLatest = d.toString().replaceAll(":", "-");
			String reportsFolder = d.toString().replaceAll(":", "-") + "//screenshots";
			screenshotFolderPath = System.getProperty("user.dir") + "//XtentReports//" + reportsFolder;
			String reportFolderPath = System.getProperty("user.dir") + "//XtentReports//"
					+ d.toString().replaceAll(":", "-");

			File f = new File(screenshotFolderPath);
			f.mkdirs();// create dynamic report folder name + screenshots
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFolderPath);
			sparkReporter.config().setReportName("Production Regression Testing");
			sparkReporter.config().setDocumentTitle("Automation Reports");
			sparkReporter.config().setTheme(Theme.STANDARD);
			sparkReporter.config().setEncoding("utf-8");

			extent.attachReporter(sparkReporter);
		}
		return extent;
	}
	
	
	public static synchronized ExtentTest getTest() {
		System.out.println("Came to get the Test");
		return extentTest.get();
    }

    public static synchronized void setTest(ExtentTest test) {
    	System.out.println("Test is set");
        extentTest.set(test);
    }
}
