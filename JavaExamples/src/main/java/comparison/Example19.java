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

// 19-resource-cleanup: Deterministic resource cleanup
// Read lessons/19-resource-cleanup.md, then compare the matching source in the other project.
final class Example19 {
    static void run() throws Exception {
        try (var resource = new Tracked()) { say("using resource"); }
    }
    static void say(Object value) { System.out.println(value); }
    static final class Tracked implements AutoCloseable { public void close() { say("closed"); } }
}
