// 24-regex: Regular expressions and named groups
// Read lessons/24-regex.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example24 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var match = Regex.Match("order-42", @"^order-(?<id>\d+)$");
        Say($"id: {match.Groups["id"].Value}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
