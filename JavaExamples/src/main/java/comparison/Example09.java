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

// 09-inheritance: Inheritance and virtual dispatch
// Read lessons/09-inheritance.md, then compare the matching source in the other project.
final class Example09 {
    static void run() throws Exception {
        Animal animal = new Dog();
        say(animal.speak());
    }
    static void say(Object value) { System.out.println(value); }
    static abstract class Animal { abstract String speak(); }
    static final class Dog extends Animal { @Override String speak() { return "woof"; } }
}
