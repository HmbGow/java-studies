// 44-sorting: Comparators and deterministic multi-key sorting
// Read lessons/44-sorting.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example44 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var people = new[] { new Person("Bia", 30), new Person("Ana", 30), new Person("Zoe", 20) };
        var ordered = people.OrderBy(x => x.Age).ThenBy(x => x.Name, StringComparer.Ordinal);
        Say(string.Join(",", ordered.Select(x => x.Name)));
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed record Person(string Name, int Age);
}
