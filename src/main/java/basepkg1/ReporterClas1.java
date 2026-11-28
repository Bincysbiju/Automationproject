package basepkg1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ReporterClas1 {
	public static ExtentReports sam() {
        // Create Reports folder
        File folder = new File("./reports");
        if (!folder.exists()) {
            folder.mkdirs();
        }
        
        ExtentSparkReporter reporter = new ExtentSparkReporter("./reports/report.html");
        reporter.config().setDocumentTitle("Automation Report");
        reporter.config().setReportName("TutorialsNinja Automation");
        reporter.config().setTheme(Theme.DARK);
        
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        
        extent.setSystemInfo("Tester", "bincy");
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Browser", "Chrome");
        
        return extent;
    }
    

	public static String screenshotmethodString(WebDriver driver, String screenshotname) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        File folder = new File("./screenshot");
        if (!folder.exists()) {
            folder.mkdirs();
        }
        
        String destination = "./screenshot/" + screenshotname + ".png";
        FileHandler.copy(src, new File(destination));
        
        return destination;
    }

}
