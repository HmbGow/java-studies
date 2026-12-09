// 41-result-types: Explicit outcomes with records and sealed types
// Read lessons/41-result-types.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example41 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Outcome outcome = new Missing("order-42");
        var message = outcome switch {
            Found(var value) => $"found: {value}",
            Missing(var key) => $"missing: {key}",
            _ => throw new InvalidOperationException("unknown outcome")
        };
        Say(message);
    }
    static void Say(object value) => Console.WriteLine(value);
    abstract record Outcome;
    sealed record Found(string Value) : Outcome;
    sealed record Missing(string Key) : Outcome;
}
