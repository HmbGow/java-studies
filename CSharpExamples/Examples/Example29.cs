// 29-partial-failure: Partial results and exception recovery
// Read lessons/29-partial-failure.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example29 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        Task<string> profile = Task.FromResult("Henrique");
        Task<string> recommendations = Task.FromException<string>(new IOException("downstream"));
        var safe = RecoverAsync(recommendations);
        await Task.WhenAll(profile, safe);
        Say($"profile: {await profile}");
        Say($"recommendations: {await safe}");
    }
    static void Say(object value) => Console.WriteLine(value);
    static async Task<string> RecoverAsync(Task<string> task) { try { return await task; } catch (IOException) { return "unavailable"; } }
}
