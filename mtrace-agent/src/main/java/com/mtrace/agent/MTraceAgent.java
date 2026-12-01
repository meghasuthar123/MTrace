package com.mtrace.agent;
import java.lang.instrument.Instrumentation;
public class MTraceAgent {
    public static void premain(String agentArgs,Instrumentation instrumentation){
        System.out.println("===========================");
        System.out.println("   MTrace Agent Started  ");
        System.out.println("===========================");
        System.out.println("===========================");
        System.out.println("Agent arguments: " + agentArgs);
        System.out.println("JVM Instrumentation initialized!");
    }
}
