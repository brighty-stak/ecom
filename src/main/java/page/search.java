package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class search {
	WebDriver driver;
    public void SearchPage(WebDriver driver) { this.driver = driver; }

    public void search(String keyword) {
        WebElement search = driver.findElement(By.tagName("input"));
        search.sendKeys(keyword);
        search.submit();
    }
}
