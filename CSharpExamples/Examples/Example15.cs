// 15-grouping: Grouping, aggregation, and duplicate keys
// Read lessons/15-grouping.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example15 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var orders = new[] { new Order("US", 10), new Order("BR", 20), new Order("US", 5) };
        var totals = orders.GroupBy(x => x.Region).ToDictionary(g => g.Key, g => g.Sum(x => x.Amount));
        foreach (var key in totals.Keys.Order()) Say($"{key}: {totals[key]}");
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed record Order(string Region, int Amount);
}
