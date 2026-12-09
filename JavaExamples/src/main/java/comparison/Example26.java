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

// 26-metadata: Attributes and runtime annotations
// Read lessons/26-metadata.md, then compare the matching source in the other project.
final class Example26 {
    static void run() throws Exception {
        var annotation = Endpoint.class.getAnnotation(Route.class);
        say("route: " + annotation.value());
    }
    static void say(Object value) { System.out.println(value); }
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE)
    @interface Route { String value(); }
    @Route("/orders") static final class Endpoint {}
}
