// 07-equality: Value equality and hash keys
// Read lessons/07-equality.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example07 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var quantities = new Dictionary<ProductKey, int> { [new("SNES", "US")] = 10 };
        Say($"quantity: {quantities[new("SNES", "US")]}");
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed record ProductKey(string Console, string Region);
}
