package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.BaseClass.DwsLogin;

public class TakeScreenshotWithListerners extends DwsLogin implements ITestListener {
	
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

			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		System.out.println("ontestfailure");
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		String date = LocalDateTime.now().toString().replaceAll(":", ".");
		File from=ts.getScreenshotAs(OutputType.FILE);
		File to = new File ("src\\test\\resources\\ScreenShot"+date+".png");
		try {
			FileHandler.copy(from, to);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
