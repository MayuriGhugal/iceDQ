package utils;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class propertyreader {
	  Properties prop;

	    WebDriver driver;
	    WebDriverWait wait;

	    public propertyreader(String filePath) {
	        try {
	            prop = new Properties();
	            FileInputStream fis = new FileInputStream(
	                System.getProperty("user.dir") + "/" + filePath
	            );
	            prop.load(fis);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public String get(String key) {
	        return prop.getProperty(key);
	    }
}
