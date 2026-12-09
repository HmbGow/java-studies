// 09-inheritance: Inheritance and virtual dispatch
// Read lessons/09-inheritance.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example09 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Animal animal = new Dog();
        Say(animal.Speak());
    }
    static void Say(object value) => Console.WriteLine(value);
    abstract class Animal { public abstract string Speak(); }
    sealed class Dog : Animal { public override string Speak() => "woof"; }
}
