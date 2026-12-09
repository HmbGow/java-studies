// 12-variance: Generic variance and producer/consumer roles
// Read lessons/12-variance.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example12 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        IEnumerable<Dog> dogs = new List<Dog> { new() };
        IEnumerable<Animal> animals = dogs; // IEnumerable<out T> is covariant.
        var destination = new List<Animal>();
        destination.AddRange(animals);
        Say($"copied: {destination.Count}");
    }
    static void Say(object value) => Console.WriteLine(value);
    class Animal {}
    sealed class Dog : Animal {}
}
