package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/** Retries a failed test at most once; avoid using retries to hide product defects. */
public class RetryOnceAnalyzer implements IRetryAnalyzer {
    private int retryCount;
    private static final int MAX_RETRIES = 1;

    @Override
    public synchronized boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRIES) {
            retryCount++;
            return true;
        }
        return false;
    }
}
