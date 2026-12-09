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

// 15-grouping: Grouping, aggregation, and duplicate keys
// Read lessons/15-grouping.md, then compare the matching source in the other project.
final class Example15 {
    static void run() throws Exception {
        var orders = List.of(new Order("US", 10), new Order("BR", 20), new Order("US", 5));
        var totals = orders.stream().collect(Collectors.groupingBy(Order::region, Collectors.summingInt(Order::amount)));
        for (var key : new TreeSet<>(totals.keySet())) say(key + ": " + totals.get(key));
    }
    static void say(Object value) { System.out.println(value); }
    record Order(String region, int amount) {}
}
