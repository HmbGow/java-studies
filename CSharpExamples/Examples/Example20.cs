// 20-money: Decimal arithmetic and rounding
// Read lessons/20-money.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example20 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        decimal price = 19.90m;
        decimal result = decimal.Round(price * 1.10m, 2, MidpointRounding.AwayFromZero);
        Say(result.ToString("F2", CultureInfo.InvariantCulture));
        Say($"numeric equality: {(1.0m == 1.00m).ToString().ToLowerInvariant()}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
