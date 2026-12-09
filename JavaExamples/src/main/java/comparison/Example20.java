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

// 20-money: Decimal arithmetic and rounding
// Read lessons/20-money.md, then compare the matching source in the other project.
final class Example20 {
    static void run() throws Exception {
        var price = new BigDecimal("19.90"); // Avoid new BigDecimal(19.90).
        var result = price.multiply(new BigDecimal("1.10")).setScale(2, RoundingMode.HALF_UP);
        say(result.toPlainString());
        say("numeric equality: " + (new BigDecimal("1.0").compareTo(new BigDecimal("1.00")) == 0));
    }
    static void say(Object value) { System.out.println(value); }

}
