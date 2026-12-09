// 30-cancellation: Cooperative cancellation and interruption
// Read lessons/30-cancellation.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example30 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        using var cts = new CancellationTokenSource();
        var worker = WorkAsync(cts.Token);
        cts.Cancel();
        try { await worker; }
        catch (OperationCanceledException) { Say("worker acknowledged cancellation"); }
    }
    static void Say(object value) => Console.WriteLine(value);
    static async Task WorkAsync(CancellationToken token) => await Task.Delay(60_000, token);
}
