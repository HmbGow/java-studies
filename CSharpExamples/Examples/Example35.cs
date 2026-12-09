// 35-concurrent-maps: Concurrent maps and atomic per-key updates
// Read lessons/35-concurrent-maps.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example35 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var counts = new ConcurrentDictionary<string, int>();
        await Task.WhenAll(Enumerable.Range(0, 4).Select(_ => Task.Run(() => {
            for (int i = 0; i < 1000; i++) counts.AddOrUpdate("orders", 1, (_, current) => current + 1);
        })));
        Say($"orders: {counts["orders"]}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
