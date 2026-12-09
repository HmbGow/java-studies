// 06-collections: Lists, sets, maps, and missing keys
// Read lessons/06-collections.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example06 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var names = new List<string> { "Ana", "Ana", "Bia" };
        var distinct = new HashSet<string>(names);
        var counts = new Dictionary<string, int>();
        foreach (var name in names) counts[name] = counts.GetValueOrDefault(name) + 1;
        Say($"distinct: {distinct.Count}");
        Say($"Ana: {counts["Ana"]}");
        Say($"missing: {counts.TryGetValue("Zoe", out _).ToString().ToLowerInvariant()}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
