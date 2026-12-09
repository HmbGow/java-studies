// 03-methods: Methods, overloads, and arguments
// Read lessons/03-methods.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example03 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Say($"sum: {Add(2, 3)}");
        Say(Greet("Henrique"));
        Say(Greet("Henrique", "Hello"));
    }
    static void Say(object value) => Console.WriteLine(value);
    static int Add(int a, int b) => a + b;
    static string Greet(string name, string prefix = "Hi") => $"{prefix} {name}";
}
