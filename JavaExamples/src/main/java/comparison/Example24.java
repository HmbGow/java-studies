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

// 24-regex: Regular expressions and named groups
// Read lessons/24-regex.md, then compare the matching source in the other project.
final class Example24 {
    static void run() throws Exception {
        var matcher = Pattern.compile("^order-(?<id>\\d+)$").matcher("order-42");
        if (!matcher.matches()) throw new IllegalStateException("invalid order");
        say("id: " + matcher.group("id"));
    }
    static void say(Object value) { System.out.println(value); }

}
