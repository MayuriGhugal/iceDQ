package utils;

import org.openqa.selenium.By;

public class locatorsutils {
	 static propertyreader locators =
		        new propertyreader("src/test/resources/locators.properties");

		    public static By getLocator(String key) {

		        String value = locators.get(key);

		        if (key.contains(".id")) {
		            return By.id(value);
		        }
		        else if (key.contains(".xpath")) {
		            return By.xpath(value);
		        }
		        else if (key.contains(".css")) {
		            return By.cssSelector(value);
		        }

		        throw new RuntimeException("Invalid locator: " + key);
		    }
}
