// 08-records: Records and shallow immutability
// Read lessons/08-records.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example08 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var original = new Customer("Henrique", new List<string> { "backend" });
        var renamed = original with { Name = "Henry" };
        renamed.Tags.Add("java");
        Say($"original: {original.Name}");
        Say($"renamed: {renamed.Name}");
        Say($"shared tags: {original.Tags.Count}");
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed record Customer(string Name, List<string> Tags);
}
