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

// 13-lambdas: Lambdas, delegates, and functional interfaces
// Read lessons/13-lambdas.md, then compare the matching source in the other project.
final class Example13 {
    static void run() throws Exception {
        int threshold = 10; // Captured locals must be final or effectively final.
        Predicate<Integer> expensive = price -> price > threshold;
        Function<Integer, Integer> addTax = price -> price + 2;
        say("expensive: " + expensive.test(12));
        say("taxed: " + addTax.apply(12));
    }
    static void say(Object value) { System.out.println(value); }

}
