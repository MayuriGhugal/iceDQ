package Pages;

import static utils.locatorsutils.getLocator;

import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Base.BaseClass;
import utils.ExcelUtils;
import utils.propertyreader;
import utils.waitutils;

public class connectionpage {

    WebDriver driver;
    waitutils wait;
    public static final Logger log = LogManager.getLogger(BaseClass.class);
    public static propertyreader locators = new propertyreader("/src/test/resources/locators.properties");
    
    public connectionpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new waitutils(driver);
    }
   
      private By Loader = getLocator("loader.css");
	  private By connectionBtn = getLocator("connectionclick1.button.xpath");
	  private By Workspaceddlclick = getLocator("workspaceddl.ddl.xpath");
	  private By workspaceddlsearch = getLocator("workspaceselect.searchoption.xpath");
	  private By workspaceddlselect =getLocator("workspaceselect.selectoption.xpath");
	  private By Okbtn = getLocator("Okbtn.button.xpath");
	  private By newConnectionBtn = getLocator("newConnectionBtn.button.xpath");
	  private By oracleBtn = getLocator("Oraclebtn.button.xpath");
	  private By ConnectionNametext = getLocator("ConnectionName.text.id");
	  private By ConnectionHosttext =getLocator("ConnectionHost.text.id");
	  private By ConnectionPorttext = getLocator("ConnectionPort.text.id");
	  private By Databasenametext = getLocator("Databasename.text.id");
	  private By Secretddlclick =getLocator("Secret.ddl.xpath");
	  private By Secretselect =getLocator("Secretselect.selectoption.xpath");
	  private By UsernameConntext = getLocator("UsernameConn.text.id");
	  private By PasswordConnddl = getLocator("PasswordConn.ddl.xpath");
	  private By PasswordConnselect = getLocator("PasswordConn.selectoption.xpath");
	  private By Savebutton = getLocator("SaveBtn.button.xpath");
	  private By Savebuttontoast = getLocator("SaveBtn.Toast.xpath");
	  private By Testbutton = getLocator("Testbtn.button.xpath");
      private By Testbuttontoast = getLocator("TestBtn.Toast.xpath");

    public void createConnection() {
        wait.click(connectionBtn);
        wait.click(newConnectionBtn);
    }
    
    
    
    public void connectionclick() {
		try{
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(connectionBtn);
		  log.info("Connectors button is Visible");
        wait.click(connectionBtn);
        log.info("Connectors button is Clickable");
        log.info("Click on Connectors option.");
	}catch (Exception e) {
		  log.error("Connectors click failed: " + e.getMessage());
		   throw e; 
    }
    }
	
	public void WorkspaceDDL() {
		try {
        
        wait.waitForInvisiblity(Loader);

        String workspaceName = ExcelUtils.getExcelData("sheet2",1, 0);

        wait.waitForVisibility(Workspaceddlclick);
        wait.click(Workspaceddlclick);
        log.info("Clicked Workspace dropdown");
        
        
        wait.waitForVisibility(workspaceddlsearch);
        wait.sendKeys(workspaceddlsearch, workspaceName);
        log.info("Entered workspace: " + workspaceName);

        By option = By.xpath("//li[contains(.,'" + workspaceName + "')]");
        wait.waitForVisibility(option);
        wait.click(option);
        log.info("Workspace selected successfully");
        
        
        
    }catch (Exception e) {
    	 log.error("Workspace selection failed: " + e.getMessage());
    	   throw e; 
    }
	}

	public void OKBtn() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(Okbtn);
		log.info("Ok Button is Visible");
        wait.click(Okbtn);
		log.info("Ok Button is Clickable");
		log.info("Click on OK Button");
    	
	}catch (Exception e) {
		log.error("Ok Button Click failed: " + e.getMessage());
		   throw e; 
	    }
	}
	
	public void NewConnectionBtn() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(newConnectionBtn);
		log.info("+New Connection Button is Visible");
        wait.click(newConnectionBtn);
		log.info("+New Connection Button is Clickable");
		log.info("Click on +New Connection Button");

		}catch(Exception e){
			log.error("+New Connection Button Click failed: " + e.getMessage());
			   throw e; 
		}
	}
	public void OracleBtn() {
		try {

		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(oracleBtn);
		log.info("Oracle Button is Visible");
        wait.click(oracleBtn);
		log.info("Oracle Button is Clickable");
		log.info("Click on Oracle Button");
    	
		}catch(Exception e) {
			log.info("Oracle Button Click failed: " + e.getMessage());
			log.error("Failure", e);
		}
	}
	public void ConnectionName() {
		try {
			
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(ConnectionNametext);
		log.info("Connection Name text field is Visible");
        Random rand = new Random();
    	int randomNum = rand.nextInt(5000);
  
    
    	String connname = ExcelUtils.getExcelData("sheet2",1, 1);
    	String name = connname+randomNum;
    	 wait.sendKeys(ConnectionNametext, name);
		log.info("Connection Name Entered Successfully");
    	
	}catch(Exception e) {
		log.error("Connection Name failed: " + e.getMessage());
		   throw e; 
	}
	}
	
	public void ConnectionHost() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(ConnectionHosttext);
		log.info("Connection Host text field is Visible");
		String connhost = ExcelUtils.getExcelData("sheet2",1, 2);
   	 wait.sendKeys(ConnectionHosttext, connhost);
		log.info("Connection Host Entered Successfully");
    	
		}catch(Exception e) {
			log.error("Connection Host failed: " + e.getMessage());
			   throw e; 
		}
	}
	public void ConnectionPort() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(ConnectionPorttext);
		log.info("Connection Port text field is Visible");
		String connport = ExcelUtils.getExcelData("sheet2",1, 3);
	   	 wait.sendKeys(ConnectionPorttext, connport);
		log.info("Connection Port Entered Successfully");
    	
	}catch(Exception e) {
		log.error("Connection Port failed: " + e.getMessage());
		   throw e; 
	}
	}
	public void DatabaseName() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(Databasenametext);
        log.info("Database Name text field is Visible");
		String database = ExcelUtils.getExcelData("sheet2",1, 4);
	   	 wait.sendKeys(Databasenametext, database);
		log.info("Database Name Entered Successfully");
    	
		}catch(Exception e) {
			log.error("Database Name failed: " + e.getMessage());
			   throw e; 
		}
	}
	
	public void SecretDDL() {
		try {	
		
		wait.waitForInvisiblity(Loader);;
        wait.waitForVisibility(Secretddlclick);
        log.info("Secret dropdown list is Visible");
        wait.click(Secretddlclick);
        String secret = ExcelUtils.getExcelData("sheet2", 1, 5);
        wait.click(Secretselect);
        log.info("Secret dropdown list is Clickable");
        log.info("Click on Secret dropdown list");
        log.info("Entered secret: " + secret);
        log.info("Secret selected successfully");
       
	}catch(Exception e) {
		log.error("Secret click failed: " + e.getMessage());
		   throw e; 
	}
    }
	
	public void ConnUsername() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(UsernameConntext);
		log.info("Username text field is Visible");
		String username = ExcelUtils.getExcelData("sheet2",1, 6);
	   	 wait.sendKeys(UsernameConntext, username);
		log.info("Username Entered Successfully");
    	
		}catch(Exception e) {
			log.error("Connection Username failed: " + e.getMessage());
			   throw e; 
		}
    }
	public void ConnPassword() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(PasswordConnddl);
		log.info("Password drop down list is Visible");
        wait.click(PasswordConnddl);
		log.info("Password drop down list is Clickable");
		log.info("Click on Password dropdown list");
    	
		String secret = ExcelUtils.getExcelData("sheet2", 1, 6);
		log.info("Password search field is Clickable");
        wait.click(PasswordConnselect);
    	log.info("Password search field is Visible");
    	log.info("Entered password: " + secret);
    	log.info("Password selected successfully");

     
		}catch(Exception e) {
			log.error("Connection Password failed: " + e.getMessage());
			   throw e; 
		}
    }
	public void SaveBtn() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForVisibility(Savebutton);
		log.info("Save Button  is Visible");
        wait.click(Savebutton);
		log.info("Save Button is Clickable");
		log.info("Click on Save Button");
        WebElement success=wait.waitForVisibility(Savebuttontoast);

    String Savemessage="Connection created successfully.";
    String actualMessage = success.getText();
    if(Savemessage.equals(actualMessage))
    {
		log.info("Success Message: "+Savemessage);
    	
    }
    else
    {
		log.info("Error Message: "+actualMessage);
    	
    }
		}catch(Exception e) {
			log.error("Connection Saved failed: " + e.getMessage());
			   throw e; 
		}

    }
	public void TestBtn() {
		try {
		wait.waitForInvisiblity(Loader);
		wait.waitForInvisiblity(Testbuttontoast);
		wait.waitForVisibility(Testbutton);
		log.info("Test Button is Visible");
        wait.click(Testbutton);
		log.info("Test Button is Clickable");
		log.info("Click on Test Button");
        WebElement success=wait.waitForVisibility(Testbuttontoast);

    String Savemessage="Connection tested successfully.";
    String actualMessage = success.getText();
    if(Savemessage.equals(actualMessage))
    {
    	log.info("Success Message: "+Savemessage);
    	
    }
    else
    {
		log.info("Error Message: "+actualMessage);
    	
    }

    
	}catch(Exception e) {
		log.error("Connection test failed: " + e.getMessage());
		   throw e; 
	}
	}
}
