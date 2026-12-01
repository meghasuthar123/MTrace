package com.mtrace.demo;

public class DemoApplication {

    public static void main(String[] args) {

        System.out.println("Demo Application Started!");

        processOrder();

        calculateTotal();

        slowMethod();

        System.out.println("Demo Application Finished!");
    }

    public static void processOrder() {

        System.out.println("Processing order...");

    }

    public static void calculateTotal() {

        int total = 100 + 200 + 300;

        System.out.println("Total amount: " + total);

    }

    public static void slowMethod() {

        System.out.println("Slow method started...");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Slow method completed!");

    }
}