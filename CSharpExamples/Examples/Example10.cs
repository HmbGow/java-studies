// 10-dependency-injection: Interfaces and constructor injection
// Read lessons/10-dependency-injection.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example10 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var service = new OrderService(new FixedPrice());
        Say($"price: {service.Price()}");
    }
    static void Say(object value) => Console.WriteLine(value);
    interface IPrice { int Get(); }
    sealed class FixedPrice : IPrice { public int Get() => 42; }
    sealed class OrderService(IPrice prices) { public int Price() => prices.Get(); }
}
