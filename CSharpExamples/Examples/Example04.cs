// 04-nullability: Nulls, nullable values, and Optional
// Read lessons/04-nullability.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example04 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        string? name = null;
        Say(name?.ToUpperInvariant() ?? "UNKNOWN");
        int? age = null;
        Say($"age: {age ?? 0}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
