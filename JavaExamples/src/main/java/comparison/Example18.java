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

// 18-exceptions: Checked and unchecked exceptions
// Read lessons/18-exceptions.md, then compare the matching source in the other project.
final class Example18 {
    static void run() throws Exception {
        try { load(); }
        catch (IOException ex) { say("handled I/O failure"); }
    }
    static void say(Object value) { System.out.println(value); }
    static void load() throws IOException { throw new IOException("disk unavailable"); }
}
