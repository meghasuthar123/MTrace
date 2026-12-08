
package com.mtrace.agent;

import com.mtrace.agent.model.MonitoringEvent;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class MonitoringEventSender {

    private static final HttpClient CLIENT =
            HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(5))
                    .build();

    public static void send(MonitoringEvent event) {

        String sessionId = System.getProperty("mtrace.sessionId");
        String token = System.getProperty("mtrace.token");

        String backendUrl = System.getProperty(
                "mtrace.backendUrl",
                "http://localhost:8080"
        );

        if (sessionId == null || token == null) {
            System.out.println(
                    "[MTRACE] Session ID or JWT token is missing!"
            );
            return;
        }

        String json = "{"
                + "\"methodName\":\"" + escape(event.getMethodName()) + "\","
                + "\"executionTime\":" + event.getExecutionTime() + ","
                + "\"invocationCount\":" + event.getInvocationCount() + ","
                + "\"slow\":" + event.isSlow() + ","
                + "\"exception\":"
                + (event.getException() == null
                ? "null"
                : "\"" + escape(event.getException()) + "\"")
                + "}";

        String url = backendUrl
                + "/api/monitoring/sessions/"
                + sessionId
                + "/events";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .timeout(Duration.ofSeconds(10))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        CLIENT.sendAsync(
                request,
                HttpResponse.BodyHandlers.ofString()
        ).thenAccept(response -> {

            if (response.statusCode() == 200) {
                System.out.println(
                        "[MTRACE] Event sent successfully!"
                );
            } else {
                System.out.println(
                        "[MTRACE] Backend error: "
                                + response.statusCode()
                                + " - "
                                + response.body()
                );
            }

        }).exceptionally(error -> {
            System.out.println(
                    "[MTRACE] Failed to send event: "
                            + error.getMessage()
            );
            return null;
        });
    }

    private static String escape(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
