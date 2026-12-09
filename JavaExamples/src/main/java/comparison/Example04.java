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

// 04-nullability: Nulls, nullable values, and Optional
// Read lessons/04-nullability.md, then compare the matching source in the other project.
final class Example04 {
    static void run() throws Exception {
        String name = null;
        say(Optional.ofNullable(name).map(s -> s.toUpperCase(Locale.ROOT)).orElse("UNKNOWN"));
        Integer age = null; // Unboxing this directly to int would throw.
        say("age: " + (age == null ? 0 : age));
    }
    static void say(Object value) { System.out.println(value); }

}
