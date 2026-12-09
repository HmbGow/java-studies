// 26-metadata: Attributes and runtime annotations
// Read lessons/26-metadata.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example26 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var attribute = typeof(Endpoint).GetCustomAttribute<RouteAttribute>()!;
        Say($"route: {attribute.Path}");
    }
    static void Say(object value) => Console.WriteLine(value);
    [AttributeUsage(AttributeTargets.Class)]
    sealed class RouteAttribute(string path) : Attribute { public string Path { get; } = path; }
    [Route("/orders")] sealed class Endpoint {}
}
