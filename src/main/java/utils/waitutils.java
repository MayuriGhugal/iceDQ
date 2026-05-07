package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitutils {
	 WebDriver driver;
	    WebDriverWait wait;

	    public waitutils(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    }
	    
	    public WebElement waitForVisibility(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public WebElement waitForVisibility(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    public boolean waitForInvisiblity(By locator) {
	        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	    }

	    public void click(By locator) {
	        waitForVisibility(locator).click();
	    }

	    public void sendKeys(By locator, String text) {
	        waitForVisibility(locator).sendKeys(text);
	    }

	    public void sendKeys(WebElement element, String value) {
	        waitForVisibility(element);
	        element.clear();
	        element.sendKeys(value);
	    }
}
