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

// 43-immutable-snapshots: Read-only views versus defensive snapshots
// Read lessons/43-immutable-snapshots.md, then compare the matching source in the other project.
final class Example43 {
    static void run() throws Exception {
        var source = new ArrayList<>(List.of("C#"));
        var view = Collections.unmodifiableList(source);
        var snapshot = List.copyOf(source);
        source.add("Java");
        say("view size: " + view.size());
        say("snapshot size: " + snapshot.size());
    }
    static void say(Object value) { System.out.println(value); }

}
