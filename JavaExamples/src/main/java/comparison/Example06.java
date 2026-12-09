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

// 06-collections: Lists, sets, maps, and missing keys
// Read lessons/06-collections.md, then compare the matching source in the other project.
final class Example06 {
    static void run() throws Exception {
        var names = new ArrayList<>(List.of("Ana", "Ana", "Bia"));
        var distinct = new HashSet<>(names);
        var counts = new HashMap<String, Integer>();
        for (var name : names) counts.merge(name, 1, Integer::sum);
        say("distinct: " + distinct.size());
        say("Ana: " + counts.get("Ana"));
        say("missing: " + counts.containsKey("Zoe"));
    }
    static void say(Object value) { System.out.println(value); }

}
