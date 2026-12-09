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

// 21-dates: Instants, offsets, and calendar dates
// Read lessons/21-dates.md, then compare the matching source in the other project.
final class Example21 {
    static void run() throws Exception {
        var instant = Instant.parse("2026-12-07T18:00:00Z");
        say("UTC hour: " + instant.atOffset(ZoneOffset.UTC).getHour());
        say("offset hour: " + instant.atOffset(ZoneOffset.ofHours(-3)).getHour());
        say("days: " + java.time.temporal.ChronoUnit.DAYS.between(LocalDate.of(2026,12,7), LocalDate.of(2026,12,8)));
    }
    static void say(Object value) { System.out.println(value); }

}
