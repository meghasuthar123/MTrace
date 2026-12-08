
package com.mtrace.mtrace_backend.dto;

public class MonitoringEventRequest {

    private String methodName;
    private long executionTime;
    private long invocationCount;
    private boolean slow;
    private String exception;

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    public long getInvocationCount() {
        return invocationCount;
    }

    public void setInvocationCount(long invocationCount) {
        this.invocationCount = invocationCount;
    }

    public boolean isSlow() {
        return slow;
    }

    public void setSlow(boolean slow) {
        this.slow = slow;
    }

    public String getException() {
        return exception;
    }

    public void setException(String exception) {
        this.exception = exception;
    }
}
