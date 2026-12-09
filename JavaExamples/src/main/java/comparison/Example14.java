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

// 14-pipelines: LINQ and Stream filtering and mapping
// Read lessons/14-pipelines.md, then compare the matching source in the other project.
final class Example14 {
    static void run() throws Exception {
        var values = List.of(1, 2, 3, 4);
        var result = values.stream().filter(x -> x % 2 == 0).map(x -> x * 10).toList();
        say(result.stream().map(Object::toString).collect(Collectors.joining(",")));
    }
    static void say(Object value) { System.out.println(value); }

}
