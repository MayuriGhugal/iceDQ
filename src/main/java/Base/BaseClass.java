package Base;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import reports.ExtentManager;
import utils.Screenshotutils;
import utils.propertyreader;
import utils.waitutils;

public class BaseClass {
	 public WebDriver driver;
	    public propertyreader config;
	    public static waitutils wait;
	    public ExtentTest test;
	    public ExtentReports extent;
	    
	    public static final Logger log = LogManager.getLogger(BaseClass.class);
	    
	    @BeforeSuite
	    public void startReport() {
	    	extent = ExtentManager.getInstance();
	    }
	    @BeforeMethod
	    public void setup(Method method) {

	        config = new propertyreader("src/test/resources/config.properties");

	        try {
	        	//WebDriverManager.edgedriver().setup();
	        	//driver = new EdgeDriver();
	        	
	        	//System.setProperty("webdriver.edge.driver","D:\\EdgeDriver\\msedgedriver.exe");
	        	//EdgeDriver driver = new EdgeDriver();
	        	
	        	//WebDriverManager.chromedriver().setup();
	        	driver = new ChromeDriver();
	            wait = new waitutils(driver);

	            driver.manage().window().maximize();
	            log.info("Microsoft Edge Browser Launch successfully.");
	            test = extent.createTest(method.getName());

	            driver.get(config.get("url"));
	            log.info("URL Enter Successfully.");
	          
	           // ExtentManager.startTest("Test Started");

	        } catch (Exception e) {
	            log.error("Browser launch failed: " + e.getMessage());
	            throw e; 
	        }
	    }

	    @AfterMethod
	    public void tearDown(ITestResult result) {

	        if (result.getStatus() == ITestResult.FAILURE) {

	            String path = Screenshotutils.captureScreenshot(driver, result.getName());

	            test.fail("Test Failed",
	                MediaEntityBuilder.createScreenCaptureFromPath(path).build());

	        } else if (result.getStatus() == ITestResult.SUCCESS) {

	            test.pass("Test Passed");

	        } else if (result.getStatus() == ITestResult.SKIP) {

	            test.skip("Test Skipped");
	        }

	        driver.quit();
	}
	    @AfterSuite
	    public void endReport() {
	        extent.flush();
	    }
}
