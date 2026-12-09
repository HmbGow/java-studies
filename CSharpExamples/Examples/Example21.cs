// 21-dates: Instants, offsets, and calendar dates
// Read lessons/21-dates.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example21 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var instant = DateTimeOffset.Parse("2026-12-07T18:00:00Z", CultureInfo.InvariantCulture);
        Say($"UTC hour: {instant.UtcDateTime.Hour}");
        Say($"offset hour: {instant.ToOffset(TimeSpan.FromHours(-3)).Hour}");
        Say($"days: {new DateOnly(2026, 12, 8).DayNumber - new DateOnly(2026, 12, 7).DayNumber}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
