package util;



import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                new ExtentSparkReporter(
                    System.getProperty("user.dir")
                    + "/target/ExtentReport/ExtentReport.html"
                );

            spark.config().setReportName("Cucumber Selenium Extent Report");
            spark.config().setDocumentTitle("Automation Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}

