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

// 01-variables: Variables, primitives, and reference assignment
// Read lessons/01-variables.md, then compare the matching source in the other project.
final class Example01 {
    static void run() throws Exception {
        int count = 3;
        var label = "orders";
        var first = new ArrayList<Integer>(List.of(count));
        var second = first; // Java also passes reference values by value.
        second.add(4);
        say(label + ": " + first.size());
        say("integer division: " + (5 / 2));
    }
    static void say(Object value) { System.out.println(value); }

}
