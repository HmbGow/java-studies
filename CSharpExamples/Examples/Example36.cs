// 36-bounded-concurrency: Semaphores and downstream concurrency limits
// Read lessons/36-bounded-concurrency.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example36 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        using var gate = new SemaphoreSlim(2);
        int active = 0, maximum = 0;
        var maximumGate = new object();
        await Task.WhenAll(Enumerable.Range(0, 8).Select(async _ => {
            await gate.WaitAsync();
            try {
                int current = Interlocked.Increment(ref active);
                lock (maximumGate) maximum = Math.Max(maximum, current);
                await Task.Delay(10);
            } finally { Interlocked.Decrement(ref active); gate.Release(); }
        }));
        Say($"within limit: {(maximum <= 2 && maximum > 0).ToString().ToLowerInvariant()}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
