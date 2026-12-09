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

// 41-result-types: Explicit outcomes with records and sealed types
// Read lessons/41-result-types.md, then compare the matching source in the other project.
final class Example41 {
    static void run() throws Exception {
        Outcome outcome = new Missing("order-42");
        var message = switch (outcome) {
            case Found(var value) -> "found: " + value;
            case Missing(var key) -> "missing: " + key;
        };
        say(message);
    }
    static void say(Object value) { System.out.println(value); }
    sealed interface Outcome permits Found, Missing {}
    record Found(String value) implements Outcome {}
    record Missing(String key) implements Outcome {}
}
