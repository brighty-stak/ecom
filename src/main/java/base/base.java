package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import extent.report.ExtentManager;

public class base {
	 public  WebDriver driver;
	    public ExtentReports extent;
	    public  ExtentTest test;

	    @BeforeTest
	    public void startReport() {
	        extent = ExtentManager.getReports();
	    }

	    @BeforeMethod
	    public void setup() {
	       
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @AfterMethod
	    public void teardown() {
	        driver.quit();
	    }

	    @AfterTest
	    public void endReport() {
	        extent.flush();
	    }
	}

