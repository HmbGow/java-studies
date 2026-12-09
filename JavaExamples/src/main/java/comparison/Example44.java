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

// 44-sorting: Comparators and deterministic multi-key sorting
// Read lessons/44-sorting.md, then compare the matching source in the other project.
final class Example44 {
    static void run() throws Exception {
        var people = List.of(new Person("Bia", 30), new Person("Ana", 30), new Person("Zoe", 20));
        var ordered = people.stream().sorted(Comparator.comparingInt(Person::age).thenComparing(Person::name)).toList();
        say(ordered.stream().map(Person::name).collect(Collectors.joining(",")));
    }
    static void say(Object value) { System.out.println(value); }
    record Person(String name, int age) {}
}
