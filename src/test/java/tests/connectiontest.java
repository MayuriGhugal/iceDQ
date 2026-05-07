package tests;
import Base.BaseClass;
import org.testng.annotations.Test;
import Pages.loginpage;
import Pages.connectionpage;
public class connectiontest extends BaseClass{

	@Test
	    public void ConnectionTest() {
	    	    loginpage login = new loginpage(driver);
	    	    login.login(config.get("user"), config.get("pass"));
	    	    
	    	 connectionpage conn = new connectionpage(driver);
             conn.connectionclick();
             conn.WorkspaceDDL();
             conn.OKBtn();
             conn.NewConnectionBtn();
        
     		 conn.OracleBtn();
     		 conn.ConnectionName();

     		 conn.ConnectionHost();
     		 conn.ConnectionPort();
     		 conn.DatabaseName();

     		 conn.SecretDDL();
     		 conn.ConnUsername();
     		 conn.ConnPassword();
     		 conn.SaveBtn();
     		 conn.TestBtn();

	    }
	}
