// 13-lambdas: Lambdas, delegates, and functional interfaces
// Read lessons/13-lambdas.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example13 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        int threshold = 10;
        Func<int, bool> expensive = price => price > threshold;
        Func<int, int> addTax = price => price + 2;
        Say($"expensive: {expensive(12).ToString().ToLowerInvariant()}");
        Say($"taxed: {addTax(12)}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
