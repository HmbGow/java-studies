// 16-lazy-evaluation: Deferred execution and stream reuse
// Read lessons/16-lazy-evaluation.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example16 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var values = new List<int> { 1, 2 };
        var query = values.Where(x => x > 1);
        values.Add(3);
        Say($"first: {query.Count()}");
        Say($"second: {query.Count()}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
