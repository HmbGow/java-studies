// 14-pipelines: LINQ and Stream filtering and mapping
// Read lessons/14-pipelines.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example14 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var values = new[] { 1, 2, 3, 4 };
        var result = values.Where(x => x % 2 == 0).Select(x => x * 10).ToList();
        Say(string.Join(",", result));
    }
    static void Say(object value) => Console.WriteLine(value);

}
