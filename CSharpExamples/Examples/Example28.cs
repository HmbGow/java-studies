// 28-fan-out: Concurrent fan-out and ordered aggregation
// Read lessons/28-fan-out.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example28 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Task<int>[] pending = [FetchAsync(10), FetchAsync(20)];
        int[] values = await Task.WhenAll(pending);
        Say($"sum: {values.Sum()}");
    }
    static void Say(object value) => Console.WriteLine(value);
    static async Task<int> FetchAsync(int value) { await Task.Delay(10); return value; }
}
