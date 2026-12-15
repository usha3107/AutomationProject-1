package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/** Re-runs a failed test once to reduce flaky failures. */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int count = 0;
    private static final int MAX_RETRY = 1;

    @Override
    public boolean retry(ITestResult result) {
        if (count < MAX_RETRY) {
            count++;
            System.out.println("Retrying test: " + result.getName() + " (attempt " + (count + 1) + ")");
            return true;
        }
        return false;
    }
}
