package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class footer {
	 WebDriver driver;
	    public void  FooterPage(WebDriver driver)
	    { this.driver = driver; }

	    public WebElement footer() {
	        return driver.findElement(By.tagName("footer"));
	    }

		
		
}
