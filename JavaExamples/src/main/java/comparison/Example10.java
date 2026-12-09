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

// 10-dependency-injection: Interfaces and constructor injection
// Read lessons/10-dependency-injection.md, then compare the matching source in the other project.
final class Example10 {
    static void run() throws Exception {
        var service = new OrderService(new FixedPrice());
        say("price: " + service.price());
    }
    static void say(Object value) { System.out.println(value); }
    interface Price { int get(); }
    static final class FixedPrice implements Price { public int get() { return 42; } }
    static final class OrderService {
        private final Price prices;
        OrderService(Price prices) { this.prices = prices; }
        int price() { return prices.get(); }
    }
}
