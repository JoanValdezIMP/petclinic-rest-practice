package org.springframework.samples.petclinic.util;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CallMonitoringAspectTests {
    @Test
    void countsSuccessfulCallsAndCanReset() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint call = mock(ProceedingJoinPoint.class);
        Object result = new Object();
        when(call.proceed()).thenReturn(result);

        assertSame(result, aspect.invoke(call));
        assertEquals(1, aspect.getCallCount());
        aspect.reset();
        assertEquals(0, aspect.getCallCount());
        assertEquals(0, aspect.getCallTime());
        verify(call).proceed();
    }

    @Test
    void countsAndPropagatesFailedCalls() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint call = mock(ProceedingJoinPoint.class);
        IllegalStateException failure = new IllegalStateException("repository failed");
        when(call.proceed()).thenThrow(failure);

        assertSame(failure, assertThrows(IllegalStateException.class, () -> aspect.invoke(call)));
        assertEquals(1, aspect.getCallCount());
    }

    @Test
    void disablingMonitoringStillInvokesTheCallWithoutCounting() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        aspect.setEnabled(false);
        ProceedingJoinPoint call = mock(ProceedingJoinPoint.class);
        Object result = new Object();
        when(call.proceed()).thenReturn(result);

        assertSame(result, aspect.invoke(call));
        assertEquals(0, aspect.getCallCount());
        verify(call).proceed();
    }
}
