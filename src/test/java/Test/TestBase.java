package Test;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.openqa.selenium.WebDriver;

public class TestBase {

	WebDriver driver;
	Logger logger = LogManager.getLogger(this.getClass());
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeSuite
	void Report() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/extentreport.html");
		extent =new ExtentReports();
		extent.attachReporter(spark);
	}
	@BeforeMethod
	void Setup() {
		test =extent.createTest("Test3");
		driver = new ChromeDriver();
		logger.info("open the chromebroswer");
		test.info("open the chromebroswer");
		
		driver.manage().window().maximize();
		logger.info("max the broswer");
		test.info("max the broswer");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		logger.info("navigate to url"+driver.getCurrentUrl());
		test.info("navigate to url"+driver.getCurrentUrl());
	}
	@AfterMethod
	void close() {
		//driver.quit();
	}
	@AfterSuite
	void compl_Report() {
		extent.flush();
	}
}
