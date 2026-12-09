// 01-variables: Variables, primitives, and reference assignment
// Read lessons/01-variables.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example01 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        int count = 3;
        var label = "orders";
        var first = new List<int> { count };
        var second = first; // Copies the reference, not the list.
        second.Add(4);
        Say($"{label}: {first.Count}");
        Say($"integer division: {5 / 2}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
