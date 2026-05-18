package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import testBase.BaseClass;

public class ExtentListener implements ITestListener {

	 ExtentReports extent=ExtentManager.getInstance();
	 ExtentTest test;
	 
	 @Override
	 public void onTestStart(ITestResult result) {
		 
		test= extent.createTest(result.getName());
	String[] groups=	result.getMethod().getGroups();
	if(groups!=null && groups.length>0) {
		test.assignCategory(groups);
	}
	 }
	 @Override
	 public void onTestSuccess(ITestResult result) {
		 
		test.pass("Test passed..");
	 }
	 @Override
	 public void onTestFailure(ITestResult result) {
		 
			test.fail(result.getThrowable());
			try {
				
				String path = ((BaseClass) result.getInstance()).captureScreen(result.getName());
			test.addScreenCaptureFromPath(path);
			}
			catch(Exception e) {
				
				e.printStackTrace();
			}
			
		 }
	 @Override
	    public void onTestSkipped(ITestResult result) {
	        test.skip("Test Skipped");
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();
	    }
}
