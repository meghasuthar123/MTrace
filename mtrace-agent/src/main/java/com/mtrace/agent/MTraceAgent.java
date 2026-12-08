
package com.mtrace.agent;

import java.lang.instrument.Instrumentation;

import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.asm.Advice;

import static net.bytebuddy.matcher.ElementMatchers.*;

public class MTraceAgent {

    public static void premain(
            String agentArgs,
            Instrumentation instrumentation) {

        System.out.println("===========================");
        System.out.println("   MTrace Agent Started");
        System.out.println("===========================");

        System.out.println("Installing Byte Buddy instrumentation...");

        new AgentBuilder.Default()

                // Ignore Java system classes and MTrace's own classes
                .ignore(
                        nameStartsWith("java.")
                                .or(nameStartsWith("javax."))
                                .or(nameStartsWith("jdk."))
                                .or(nameStartsWith("sun."))
                                .or(nameStartsWith("com.sun."))
                                .or(nameStartsWith("com.intellij."))
                                .or(nameStartsWith("org.jetbrains."))
                                .or(nameStartsWith("net.bytebuddy"))
                                .or(nameStartsWith("com.mtrace.agent."))
                )

                // Select application classes
                .type(
                        not(isInterface())
                                .and(not(isAnnotation()))
                                .and(not(isEnum()))
                )

                // Intercept their methods
                .transform((builder, typeDescription,
                            classLoader, module, protectionDomain) ->

                        builder.visit(
                                Advice.to(MethodMonitor.class)
                                        .on(
                                                isMethod()
                                                        .and(not(isAbstract()))
                                                        .and(not(isNative()))
                                        )
                        )
                )

                // Install monitoring into the JVM
                .installOn(instrumentation);

        System.out.println("MTrace instrumentation installed!");
    }
}
