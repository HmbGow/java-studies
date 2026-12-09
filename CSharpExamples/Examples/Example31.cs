// 31-timeouts: Timing out a wait versus stopping work
// Read lessons/31-timeouts.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example31 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var source = new TaskCompletionSource<int>(TaskCreationOptions.RunContinuationsAsynchronously);
        try { await source.Task.WaitAsync(TimeSpan.FromMilliseconds(10)); }
        catch (TimeoutException) { Say("wait timed out"); }
        source.SetResult(42); // The source operation survived the timeout.
        Say($"source result: {await source.Task}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
