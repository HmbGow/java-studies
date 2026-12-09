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

// 17-pattern-matching: Sealed hierarchies and pattern matching
// Read lessons/17-pattern-matching.md, then compare the matching source in the other project.
final class Example17 {
    static void run() throws Exception {
        Shape shape = new Circle(3);
        int radius = switch (shape) { case Circle(var r) -> r; };
        say("radius: " + radius);
    }
    static void say(Object value) { System.out.println(value); }
    sealed interface Shape permits Circle {}
    record Circle(int radius) implements Shape {}
}
