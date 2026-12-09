// 11-generics: Generic methods and runtime type erasure
// Read lessons/11-generics.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example11 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Say($"first: {First(new List<int> { 7, 8 })}");
        Say($"same runtime generic type: {(typeof(List<string>) == typeof(List<int>)).ToString().ToLowerInvariant()}");
    }
    static void Say(object value) => Console.WriteLine(value);
    static T First<T>(IReadOnlyList<T> values) => values[0];
}
