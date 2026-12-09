// 05-strings: String equality, Unicode, and builders
// Read lessons/05-strings.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example05 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        string first = new(new[] { 'B', 'M', 'W' });
        string second = new(new[] { 'B', 'M', 'W' });
        Say($"same text: {(first == second).ToString().ToLowerInvariant()}");
        Say($"same object: {ReferenceEquals(first, second).ToString().ToLowerInvariant()}");
        var builder = new StringBuilder();
        foreach (var part in new[] { "Java", "C#" }) builder.Append(part).Append('|');
        Say(builder.ToString());
    }
    static void Say(object value) => Console.WriteLine(value);

}
