// 33-locking: Locks and shared-state invariants
// Read lessons/33-locking.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example33 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var gate = new object();
        int counter = 0;
        await Task.WhenAll(Enumerable.Range(0, 4).Select(_ => Task.Run(() => {
            for (int i = 0; i < 1000; i++) lock (gate) counter++;
        })));
        Say($"counter: {counter}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
