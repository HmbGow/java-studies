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

// 25-reflection: Reflection and member discovery
// Read lessons/25-reflection.md, then compare the matching source in the other project.
final class Example25 {
    static void run() throws Exception {
        var type = Customer.class;
        say(type.getMethod("name").invoke(new Customer("Henrique")));
    }
    static void say(Object value) { System.out.println(value); }
    public record Customer(String name) {}
}
