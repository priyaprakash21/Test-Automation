package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener
        implements ITestListener {

    public void onTestFailure(
            ITestResult result) {

        System.out.println(
                result.getName()
                + " Failed");
    }
}