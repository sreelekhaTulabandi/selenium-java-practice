package retry;

import java.util.concurrent.atomic.AtomicInteger;
import org.testng.Assert;
import org.testng.annotations.Test;

/** A controlled example: the first attempt fails, the one permitted retry passes. */
public class RetryAnalyzerExampleTest {
    private static final AtomicInteger ATTEMPTS = new AtomicInteger();

    @Test(retryAnalyzer = RetryOnceAnalyzer.class, groups = {"retry-demo"})
    public void demonstrateSingleRetryWithoutExternalDependencies() {
        int attempt = ATTEMPTS.incrementAndGet();
        Assert.assertTrue(attempt >= 2, "The first invocation is intentionally rejected to show retry");
    }
}
