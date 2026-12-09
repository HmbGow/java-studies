// 18-exceptions: Checked and unchecked exceptions
// Read lessons/18-exceptions.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example18 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        try { Load(); }
        catch (IOException) { Say("handled I/O failure"); }
    }
    static void Say(object value) => Console.WriteLine(value);
    static void Load() => throw new IOException("disk unavailable");
}
