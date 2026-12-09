// 32-execution-model: CPU work and virtual-thread blocking work
// Read lessons/32-execution-model.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example32 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        int result = await Task.Run(() => Enumerable.Range(1, 100).Sum());
        Say($"sum: {result}");
        Say("model: ThreadPool CPU offload");
    }
    static void Say(object value) => Console.WriteLine(value);

}
