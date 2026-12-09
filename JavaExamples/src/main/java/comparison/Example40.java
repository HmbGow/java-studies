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

// 40-transaction-boundary: Atomic commit boundaries with an in-memory model
// Read lessons/40-transaction-boundary.md, then compare the matching source in the other project.
final class Example40 {
    static void run() throws Exception {
        var store = new Store();
        try { store.transfer(30, true); }
        catch (IllegalStateException ex) { say("rolled back"); }
        say("balances: " + store.balances());
        store.transfer(30, false);
        say("balances: " + store.balances());
    }
    static void say(Object value) { System.out.println(value); }
    static final class Store {
        private record Balances(int a, int b) {}
        private Balances state = new Balances(100, 0);
        synchronized void transfer(int amount, boolean failBeforeCommit) {
            var next = new Balances(state.a() - amount, state.b() + amount);
            if (failBeforeCommit) throw new IllegalStateException("simulated failure");
            state = next;
        }
        synchronized String balances() { return state.a() + "," + state.b(); }
    }
}
