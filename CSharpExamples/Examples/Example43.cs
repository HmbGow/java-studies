// 43-immutable-snapshots: Read-only views versus defensive snapshots
// Read lessons/43-immutable-snapshots.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example43 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var source = new List<string> { "C#" };
        var view = source.AsReadOnly();
        var snapshot = Array.AsReadOnly(source.ToArray());
        source.Add("Java");
        Say($"view size: {view.Count}");
        Say($"snapshot size: {snapshot.Count}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
