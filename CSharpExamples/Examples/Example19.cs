// 19-resource-cleanup: Deterministic resource cleanup
// Read lessons/19-resource-cleanup.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example19 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        using (var resource = new Tracked()) { Say("using resource"); }
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed class Tracked : IDisposable { public void Dispose() => Say("closed"); }
}
