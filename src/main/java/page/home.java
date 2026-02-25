package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class home {
	  WebDriver driver;
	     

		public void HomePage (WebDriver  driver) 
	    { this.driver = driver; }

	    public String getTitle() { return driver.getTitle(); }
	    public WebElement searchBar() { return driver.findElement(By.tagName("input")); }
	    public WebElement loginLink() { return driver.findElement(By.xpath("//a[contains(text(),'Sign in')]")); }
	}

