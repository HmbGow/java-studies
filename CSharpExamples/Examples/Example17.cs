// 17-pattern-matching: Sealed hierarchies and pattern matching
// Read lessons/17-pattern-matching.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example17 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Shape shape = new Circle(3);
        int radius = shape switch { Circle(var r) => r, _ => 0 };
        Say($"radius: {radius}");
    }
    static void Say(object value) => Console.WriteLine(value);
    abstract record Shape;
    sealed record Circle(int Radius) : Shape;
}
