package Pages;

import static utils.locatorsutils.getLocator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BaseClass;
import utils.propertyreader;
import utils.waitutils;

public class loginpage {

    public static final Logger log = LogManager.getLogger(BaseClass.class);


	    WebDriver driver;
	    waitutils wait;
	    propertyreader config;
	    propertyreader locator;
	    
	    private By username = getLocator("username.text.id");
	    private By password = getLocator("password.text.id");
	    private By loginBtn = getLocator("loginButton.button.id");
	    private By advbtn = getLocator("Advanced.Button.id");
	    private By continbtn = getLocator("ContinueURL.URL.id");
	    
	    public loginpage(WebDriver driver) {
	    	 try {
	        this.driver = driver;
	    	this.wait = new waitutils(driver);
	    	
	    	wait.waitForVisibility(advbtn);
	        log.info("Advanced Button is Visible");
	        wait.click(advbtn);
	        log.info("Advance Button Clicked Successfully");
	        
	        wait.waitForVisibility(continbtn);
	        log.info("Continue URL is Visible");
	        wait.click(continbtn);
	        log.info("Continue URL Clicked Successfully"); 
	    }
	    	 catch (Exception e) {
			   log.error("Browser launch failed: " + e.getMessage());
		        throw e; 
		        }
		    }
	    
	    

	    public void login(String user, String pass) {
	        wait.sendKeys(username, user);
	        wait.sendKeys(password, pass);
	        wait.click(loginBtn);
	    } 
}
