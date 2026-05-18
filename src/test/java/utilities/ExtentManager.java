package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {   // ✅ Singleton check

            String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
                    .format(new Date());

            String path = System.getProperty("user.dir") +
                    "/reports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(path);

            spark.config().setDocumentTitle("Functional Test Report");
            spark.config().setReportName("Sanity Report");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", System.getProperty("user.name"));
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Execution Time", timestamp);
        }

        return extent;   // ✅ always return same instance
    }
}