package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class category {
	WebDriver driver;
    public void CategoryPage(WebDriver driver)
    { this.driver = driver; }

    public WebElement categoriesSection() {
        return driver.findElement(By.xpath("//div[contains(@class,'categories')]"));
    }
}
