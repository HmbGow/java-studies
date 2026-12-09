package comparison;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.math.*;
import java.time.*;
import java.util.regex.*;
import java.lang.annotation.*;

// 38-http: Real HTTP calls against a local test server
// Read lessons/38-http.md, then compare the matching source in the other project.
final class Example38 {
    static void run() throws Exception {
        var server = com.sun.net.httpserver.HttpServer.create(new java.net.InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/orders/42", exchange -> {
            byte[] body = "order: 42".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length);
            try (var output = exchange.getResponseBody()) { output.write(body); }
            finally { exchange.close(); }
        });
        server.start();
        try (var client = java.net.http.HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build()) {
            var request = java.net.http.HttpRequest.newBuilder()
                .uri(java.net.URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/orders/42"))
                .timeout(Duration.ofSeconds(5)).GET().build();
            var response = client.sendAsync(request, java.net.http.HttpResponse.BodyHandlers.ofString()).join();
            if (response.statusCode() != 200) throw new IllegalStateException("unexpected HTTP status");
            say("status: " + response.statusCode());
            say(response.body());
        } finally { server.stop(0); }
    }
    static void say(Object value) { System.out.println(value); }

}
