package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class login {
	WebDriver driver;
    public void  LoginPage(WebDriver driver) 
    { this.driver = driver; }

    public WebElement  emailField() { return driver.findElement(By.id("login_email")); }
}
