package extent;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
public class report {
	public static class ExtentManager {
		  static ExtentReports extent;

		    public static ExtentReports getReports() {
		        if (extent == null) {
		            ExtentHtmlReporter html = new ExtentHtmlReporter("ExtentReport.html");
		            html.config().setDocumentTitle("LimeRoad Test Report");
		            html.config().setReportName("Regression Test Suite");
		            html.config().setTheme(Theme.DARK);

		            extent = new ExtentReports();
		            extent.attachReporter(html);
		        }
		        return extent;
		    }
		}
}
