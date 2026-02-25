package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.base;
import page.category;
import page.footer;
import page.home;
import page.search;

public class test extends base {
	  @Test
	    public void validateHomePageFeatures() {
	        test = extent.createTest("validateHomePageFeatures");

	        driver.get("https://www.limeroad.com/");
	        test.log(Status.INFO, "Navigated to LimeRoad");

	        // HomePage
	        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        home home = new home();
	        Assert.assertTrue(home.getTitle().contains("LimeRoad"));
	        test.log(Status.PASS, "Title contains LimeRoad");

	        Assert.assertTrue(home.searchBar().isDisplayed());
	        test.log(Status.PASS, "Search bar is visible");

	        Assert.assertTrue(home.loginLink().isDisplayed());
	        test.log(Status.PASS, "Login nav link is visible");

	        // Footer
	        footer footer = new footer();
	        Assert.assertTrue(footer.footer().isDisplayed());
	        test.log(Status.PASS, "Footer is visible");

	        // Category Section
	        category cp = new category();
	        Assert.assertTrue(cp.categoriesSection().isDisplayed());
	        test.log(Status.PASS, "Categories section is visible");
	    }

	    @Test
	    public void searchProduct() {
	        test = extent.createTest("searchProduct");

	        driver.get("https://www.limeroad.com/");
	        test.log(Status.INFO, "Opened LimeRoad home");

	        search sp = new search();
	        sp.search("dresses");
	        test.log(Status.INFO, "Performed search for dresses");

	        Assert.assertTrue(driver.getCurrentUrl().contains("search"));
	        test.log(Status.PASS, "Search results page is displayed");
	    }

}
