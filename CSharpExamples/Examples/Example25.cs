// 25-reflection: Reflection and member discovery
// Read lessons/25-reflection.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example25 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var type = typeof(Customer);
        Say(type.GetProperty(nameof(Customer.Name))!.GetValue(new Customer("Henrique"))!);
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed record Customer(string Name);
}
