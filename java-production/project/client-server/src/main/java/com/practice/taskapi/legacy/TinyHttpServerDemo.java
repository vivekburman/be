package com.practice.taskapi.legacy;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Stage 4's "before Spring Boot" step: a GET/POST task list on nothing but
 * the JDK's own {@link com.sun.net.httpserver.HttpServer} -- no framework,
 * no dependency, no {@code @RestController}. It's a standalone {@code main},
 * not part of the Spring Boot app or its test suite; run it directly to see
 * everything a framework normally does for you:
 *
 * <ul>
 *   <li>Routing by path and method is a manual {@code switch}/{@code if}
 *       chain here -- {@code @GetMapping}/{@code @PostMapping} do this for
 *       you in {@link com.practice.taskapi.TaskController}.
 *   <li>There's no request/response body (de)serialization -- Jackson does
 *       the {@code Task}-to-JSON and JSON-to-{@code TaskRequest} conversion
 *       automatically in the Spring Boot app; here it's hand-built string
 *       concatenation and a hand-rolled parse of a known-fixed JSON shape
 *       (the same technique Stage 3, Q04/Q07 used).
 *   <li>Status codes, content-type headers, and even reading the request
 *       body as bytes are all explicit calls on {@link HttpExchange}.
 * </ul>
 *
 * Run it with {@code java -cp target/classes
 * com.practice.taskapi.legacy.TinyHttpServerDemo}, then
 * {@code curl -X POST localhost:8081/tasks -d '{"title":"demo"}'} and
 * {@code curl localhost:8081/tasks}.
 */
public class TinyHttpServerDemo {
    private static final ConcurrentLinkedQueue<String> TITLES = new ConcurrentLinkedQueue<>();
    private static final AtomicLong NEXT_ID = new AtomicLong(1);

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);
        server.createContext("/tasks", TinyHttpServerDemo::handleTasks);
        server.setExecutor(null); // the default executor: one thread per request
        server.start();
        System.out.println("Tiny HTTP server listening on http://localhost:8081/tasks");
    }

    private static void handleTasks(HttpExchange exchange) throws IOException {
        try {
            switch (exchange.getRequestMethod()) {
                case "GET" -> handleGet(exchange);
                case "POST" -> handlePost(exchange);
                default -> respond(exchange, 405, "Method Not Allowed");
            }
        } finally {
            exchange.close();
        }
    }

    private static void handleGet(HttpExchange exchange) throws IOException {
        String body = "[" + TITLES.stream()
                .map(t -> "\"" + t + "\"")
                .collect(Collectors.joining(",")) + "]";
        respond(exchange, 200, body);
    }

    private static void handlePost(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        // Hand-rolled parse of a known-fixed shape, same spirit as Stage 3 Q07 --
        // a real app would use Jackson/Gson for anything beyond this trivial case.
        String title = body.replaceAll(".*\"title\":\"([^\"]*)\".*", "$1");
        long id = NEXT_ID.getAndIncrement();
        TITLES.add(title);
        respond(exchange, 201, "{\"id\":" + id + ",\"title\":\"" + title + "\"}");
    }

    private static void respond(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
