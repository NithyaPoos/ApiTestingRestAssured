package Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ChainTestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
    	
       //ChainTest.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
       // ChainTest.logPass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
//        ChainTest.logFail("Test failed", result.getThrowable());
//        String path = ScreenshotUtil.captureScreenshot(result.getMethod().getMethodName());
//        ChainTest.attachScreenshot(path);
    }

    @Override
    public void onFinish(ITestContext context) {
//        ChainTest.flush();
    }
}

