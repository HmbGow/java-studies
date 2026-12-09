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

// 03-methods: Methods, overloads, and arguments
// Read lessons/03-methods.md, then compare the matching source in the other project.
final class Example03 {
    static void run() throws Exception {
        say("sum: " + add(2, 3));
        say(greet("Henrique"));
        say(greet("Henrique", "Hello"));
    }
    static void say(Object value) { System.out.println(value); }
    static int add(int a, int b) { return a + b; }
    static String greet(String name) { return greet(name, "Hi"); }
    static String greet(String name, String prefix) { return prefix + " " + name; }
}
