// 27-async-composition: Task/await and CompletableFuture composition
// Read lessons/27-async-composition.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example27 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var answer = await FetchAsync();
        Say($"answer: {answer * 2}");
    }
    static void Say(object value) => Console.WriteLine(value);
    static async Task<int> FetchAsync() { await Task.Delay(10); return 21; }
}
