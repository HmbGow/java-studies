// 02-control-flow: Conditionals, loops, and switch expressions
// Read lessons/02-control-flow.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example02 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        int total = 0;
        for (int i = 1; i <= 4; i++) total += i;
        string state = total switch { > 5 => "large", _ => "small" };
        Say($"total: {total}");
        Say(state);
    }
    static void Say(object value) => Console.WriteLine(value);

}
