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

// 05-strings: String equality, Unicode, and builders
// Read lessons/05-strings.md, then compare the matching source in the other project.
final class Example05 {
    static void run() throws Exception {
        String first = new String(new char[] { 'B', 'M', 'W' });
        String second = new String(new char[] { 'B', 'M', 'W' });
        say("same text: " + first.equals(second));
        say("same object: " + (first == second));
        var builder = new StringBuilder();
        for (var part : List.of("Java", "C#")) builder.append(part).append('|');
        say(builder.toString());
    }
    static void say(Object value) { System.out.println(value); }

}
