// 34-atomics: Atomic counters and compare-and-swap
// Read lessons/34-atomics.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example34 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        int state = 0;
        int original = Interlocked.CompareExchange(ref state, 1, 0);
        Say($"won: {(original == 0).ToString().ToLowerInvariant()}");
        Say($"state: {Volatile.Read(ref state)}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
