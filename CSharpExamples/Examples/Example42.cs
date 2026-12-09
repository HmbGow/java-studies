// 42-idempotency: Concurrent idempotent requests with payload validation
// Read lessons/42-idempotency.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example42 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var processor = new Processor();
        var results = await Task.WhenAll(Enumerable.Range(0, 8).Select(_ => Task.Run(() => processor.Process("key-1", 100))));
        Say($"unique results: {results.Distinct().Count()}");
        Say($"executions: {processor.Executions}");
        try { processor.Process("key-1", 200); }
        catch (InvalidOperationException) { Say("payload conflict"); }
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed class Processor {
        readonly object gate = new();
        readonly Dictionary<string, (int Amount, int Receipt)> completed = new();
        int executions;
        public int Executions { get { lock (gate) return executions; } }
        public int Process(string key, int amount) {
            lock (gate) {
                if (completed.TryGetValue(key, out var previous)) {
                    if (previous.Amount != amount) throw new InvalidOperationException("key payload mismatch");
                    return previous.Receipt;
                }
                int receipt = ++executions;
                completed.Add(key, (amount, receipt));
                return receipt;
            }
        }
    }
}
