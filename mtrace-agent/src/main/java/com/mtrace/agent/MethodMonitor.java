
package com.mtrace.agent;

import net.bytebuddy.asm.Advice;

public class MethodMonitor {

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

        System.out.println("[MTRACE] Method: " + methodName);

        System.out.println(
                "[MTRACE] Execution Time: "
                        + executionTime + " ms");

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
