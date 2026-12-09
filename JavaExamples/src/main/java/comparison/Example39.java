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

// 39-retry: Bounded retries and transient failures
// Read lessons/39-retry.md, then compare the matching source in the other project.
final class Example39 {
    static void run() throws Exception {
        int attempts = 0;
        String result = "";
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                attempts++;
                if (attempts < 3) throw new IOException("temporary");
                result = "ok";
                break;
            } catch (IOException ex) {
                if (attempt == 3) throw ex;
                Thread.sleep(5L * attempt);
            }
        }
        say("result: " + result);
        say("attempts: " + attempts);
    }
    static void say(Object value) { System.out.println(value); }

}
