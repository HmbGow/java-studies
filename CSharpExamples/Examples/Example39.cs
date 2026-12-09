// 39-retry: Bounded retries and transient failures
// Read lessons/39-retry.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example39 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        int attempts = 0;
        string result = "";
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                attempts++;
                if (attempts < 3) throw new IOException("temporary");
                result = "ok";
                break;
            } catch (IOException) when (attempt < 3) { await Task.Delay(5 * attempt); }
        }
        Say($"result: {result}");
        Say($"attempts: {attempts}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
