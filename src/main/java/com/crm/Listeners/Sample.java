package com.crm.Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Sample implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onteststart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("ontestsuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("ontestfailure");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("ontestskipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onstart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onfinish");
	}
	
	
	

}
