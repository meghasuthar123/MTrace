
package com.mtrace.agent;

import com.mtrace.agent.model.MonitoringEvent;
import net.bytebuddy.asm.Advice;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

public class MethodMonitor {

    private static final ConcurrentHashMap<String, LongAdder> invocationCounts =
            new ConcurrentHashMap<>();

    @Advice.OnMethodEnter
    public static long onEnter() {
        return System.nanoTime();
    }
    public static long recordInvocation(String methodName) {

        LongAdder counter = invocationCounts.computeIfAbsent(
                methodName,
                key -> new LongAdder()
        );

        counter.increment();

        return counter.sum();
    }
    @Advice.OnMethodExit(onThrowable = Throwable.class)
    public static void onExit(
            @Advice.Enter long startTime,
            @Advice.Origin("#t.#m") String methodName,
            @Advice.Thrown Throwable thrown) {

        long executionTime =
                (System.nanoTime() - startTime) / 1_000_000;

        long count = recordInvocation(methodName);

        boolean slow = executionTime > 1000;

        String exception = thrown == null ? null : thrown.toString();

        MonitoringEvent event = new MonitoringEvent(
                methodName,
                executionTime,
                count,
                slow,
                exception
        );

        System.out.println("[MTRACE] Method: " + event.getMethodName());
        System.out.println("[MTRACE] Execution Time: " + event.getExecutionTime() + " ms");
        System.out.println("[MTRACE] Invocation Count: " + event.getInvocationCount());

        if (event.isSlow()) {
            System.out.println("[MTRACE] WARNING: SLOW METHOD DETECTED!");
        }

        if (event.getException() != null) {
            System.out.println("[MTRACE] EXCEPTION: " + event.getException());
        }
        // Send monitoring event to Spring Boot backend
        MonitoringEventSender.send(event);
    }
}
