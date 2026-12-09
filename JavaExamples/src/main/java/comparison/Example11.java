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

// 11-generics: Generic methods and runtime type erasure
// Read lessons/11-generics.md, then compare the matching source in the other project.
final class Example11 {
    static void run() throws Exception {
        say("first: " + first(List.of(7, 8)));
        say("same runtime generic type: " + (new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass()));
    }
    static void say(Object value) { System.out.println(value); }
    static <T> T first(List<T> values) { return values.get(0); }
}
