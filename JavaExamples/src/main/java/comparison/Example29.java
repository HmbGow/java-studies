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

// 29-partial-failure: Partial results and exception recovery
// Read lessons/29-partial-failure.md, then compare the matching source in the other project.
final class Example29 {
    static void run() throws Exception {
        var profile = CompletableFuture.completedFuture("Henrique");
        var recommendations = CompletableFuture.<String>failedFuture(new IOException("downstream"));
        var safe = recommendations.exceptionally(error -> "unavailable");
        CompletableFuture.allOf(profile, safe).join();
        say("profile: " + profile.join());
        say("recommendations: " + safe.join());
    }
    static void say(Object value) { System.out.println(value); }

}
