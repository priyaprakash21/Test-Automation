package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports getReport() {

        ExtentSparkReporter spark =
                new ExtentSparkReporter(
                        "reports/report.html");

        ExtentReports report =
                new ExtentReports();

        report.attachReporter(spark);

        return report;
    }
}