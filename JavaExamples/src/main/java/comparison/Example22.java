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

// 22-files: UTF-8 files and cleanup
// Read lessons/22-files.md, then compare the matching source in the other project.
final class Example22 {
    static void run() throws Exception {
        var path = Files.createTempFile("comparison-", ".txt");
        try {
            Files.writeString(path, "Java\nC#\n", StandardCharsets.UTF_8);
            var lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            say("lines: " + lines.size());
        } finally { Files.deleteIfExists(path); }
    }
    static void say(Object value) { System.out.println(value); }

}
