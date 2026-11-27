package org.jsmart.zerocode.core.runner.e2e;

import org.jsmart.zerocode.core.domain.HostProperties;
import org.jsmart.zerocode.core.domain.JsonTestCase;
import org.jsmart.zerocode.core.tests.customrunner.TestOnlyZeroCodeUnitRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

@HostProperties(host="http://localhost", port=9998, context = "")
@RunWith(TestOnlyZeroCodeUnitRunner.class)
public class RetryMaxAndDelayEdgeCases {

    @Test
    @JsonTestCase("integration_test_files/retry/01_retry_without_max.json")
    public void testRetryWithoutMax() throws Exception {

    }

    @Test
    @JsonTestCase("integration_test_files/retry/02_retry_without_delay.json")
    public void testRetryWithoutDelay() throws Exception {

    }

    @Test
    @JsonTestCase("integration_test_files/retry/03_retry_max_zero_passing_step.json")
    public void testRetryMaxZeroPassingStep() throws Exception {

    }

    @Test
    @JsonTestCase("integration_test_files/retry/04_retry_max_zero_failing_step.json")
    public void testRetryMaxZeroFailingStep() throws Exception {

    }
}
