package org.jsmart.zerocode.core.runner;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.jsmart.zerocode.core.runner.e2e.RetryMaxAndDelayEdgeCases;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class ZeroCodeMultiStepsScenarioRunner_RetryEdgeCasesTest {

    @Test
    public void test_retryWithoutMaxOrDelayRunsStepOnce_maxZeroStillRunsAndVerifiesStep() {

        Result result = JUnitCore.runClasses(RetryMaxAndDelayEdgeCases.class);

        assertThat(result.getRunCount(), is(4));
        assertThat(result.getFailureCount(), is(1));

        Failure failure = result.getFailures().get(0);
        assertThat(failure.getDescription().getMethodName(), is("testRetryMaxZeroFailingStep"));
        assertThat(failure.getMessage().contains("NullPointerException"), is(false));
    }
}
