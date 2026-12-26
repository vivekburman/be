package com.practice.taskapi.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * A CLI client exercising every endpoint of the running Task API, using the
 * JDK's own {@link java.net.http.HttpClient} (built in since Java 11 --
 * contrast with Spring's {@code RestTemplate}/{@code WebClient} in
 * {@code TaskApiApplicationTests}, which uses {@code TestRestTemplate}).
 *
 * <p>This is a manual demo, not part of {@code mvn test}: it needs the app
 * actually running first.
 *
 * <pre>
 *   mvn spring-boot:run                                         # terminal 1
 *   mvn -q compile exec:java \
 *       -Dexec.mainClass=com.practice.taskapi.client.TaskApiClientDemo  # terminal 2
 * </pre>
 */
public class TaskApiClientDemo {
    public static void main(String[] args) throws Exception {
        String baseUrl = args.length > 0 ? args[0] : "http://localhost:8080/api/v1/tasks";
        HttpClient client = HttpClient.newHttpClient();

        System.out.println("POST " + baseUrl);
        HttpResponse<String> created = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString("{\"title\":\"Buy milk\",\"done\":false}"))
                        .build(),
                HttpResponse.BodyHandlers.ofString());
        System.out.println(created.statusCode() + " " + created.body());
        String location = created.headers().firstValue("Location").orElseThrow();

        System.out.println("GET " + location);
        HttpResponse<String> fetched = client.send(
                HttpRequest.newBuilder(URI.create(location)).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        System.out.println(fetched.statusCode() + " " + fetched.body());

        System.out.println("PUT " + location);
        HttpResponse<String> updated = client.send(
                HttpRequest.newBuilder(URI.create(location))
                        .header("Content-Type", "application/json")
                        .PUT(HttpRequest.BodyPublishers.ofString("{\"title\":\"Buy almond milk\",\"done\":true}"))
                        .build(),
                HttpResponse.BodyHandlers.ofString());
        System.out.println(updated.statusCode() + " " + updated.body());

        System.out.println("GET " + baseUrl);
        HttpResponse<String> all = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl)).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        System.out.println(all.statusCode() + " " + all.body());

        System.out.println("DELETE " + location);
        HttpResponse<String> deleted = client.send(
                HttpRequest.newBuilder(URI.create(location)).DELETE().build(),
                HttpResponse.BodyHandlers.ofString());
        System.out.println(deleted.statusCode());
    }
}
