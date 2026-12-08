
package com.mtrace.agent.model;

public class MonitoringEvent {

    private String methodName;
    private long executionTime;
    private long invocationCount;
    private boolean slow;
    private String exception;

    public MonitoringEvent(
            String methodName,
            long executionTime,
            long invocationCount,
            boolean slow,
            String exception) {

        this.methodName = methodName;
        this.executionTime = executionTime;
        this.invocationCount = invocationCount;
        this.slow = slow;
        this.exception = exception;
    }

    public String getMethodName() {
        return methodName;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public long getInvocationCount() {
        return invocationCount;
    }

    public boolean isSlow() {
        return slow;
    }

    public String getException() {
        return exception;
    }
}
