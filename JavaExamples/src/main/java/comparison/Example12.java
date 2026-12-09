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

// 12-variance: Generic variance and producer/consumer roles
// Read lessons/12-variance.md, then compare the matching source in the other project.
final class Example12 {
    static void run() throws Exception {
        List<Dog> dogs = List.of(new Dog());
        List<Animal> destination = new ArrayList<>();
        copy(dogs, destination);
        say("copied: " + destination.size());
    }
    static void say(Object value) { System.out.println(value); }
    static class Animal {}
    static final class Dog extends Animal {}
    static <T> void copy(List<? extends T> source, List<? super T> destination) {
        for (T item : source) destination.add(item);
    }
}
