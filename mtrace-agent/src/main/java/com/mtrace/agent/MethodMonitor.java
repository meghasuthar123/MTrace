
package com.mtrace.agent;

import net.bytebuddy.asm.Advice;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

import java.util.concurrent.ConcurrentHashMap;

public class MethodMonitor {
private static final ConcurrentHashMap<String,LongAdder>
    invocationCounts=new ConcurrentHashMap<>();
    @Advice.OnMethodEnter
    public static long onEnter() {
        return System.nanoTime();
    }

    @Advice.OnMethodExit(onThrowable = Throwable.class)
    public static void onExit(
            @Advice.Enter long startTime,
            @Advice.Origin("#t.#m") String methodName,
            @Advice.Thrown Throwable thrown) {

        long endTime = System.nanoTime();

        long executionTime =
                (endTime - startTime) / 1_000_000;
        long count=invocationCounts
                .computeIfAbsent(methodName,key->new LongAdder())
                        .sum();

        System.out.println("[MTRACE] Method: " + methodName);

        System.out.println(
                "[MTRACE] Execution Time: "
                        + executionTime + " ms");
        System.out.println(
                "[MTRACE] Invocation Time: "
                        + count);
        if (executionTime > 1000) {
            System.out.println(
                    "[MTRACE] WARNING: SLOW METHOD DETECTED!");
        }

        if (thrown != null) {
            System.out.println(
                    "[MTRACE] EXCEPTION: " + thrown);
        }
    }
}
