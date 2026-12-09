// 40-transaction-boundary: Atomic commit boundaries with an in-memory model
// Read lessons/40-transaction-boundary.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example40 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var store = new Store();
        try { store.Transfer(30, failBeforeCommit: true); }
        catch (InvalidOperationException) { Say("rolled back"); }
        Say($"balances: {store.Balances()}");
        store.Transfer(30, failBeforeCommit: false);
        Say($"balances: {store.Balances()}");
    }
    static void Say(object value) => Console.WriteLine(value);
    sealed class Store {
        readonly object gate = new();
        (int A, int B) state = (100, 0);
        public void Transfer(int amount, bool failBeforeCommit) {
            lock (gate) {
                var next = (A: state.A - amount, B: state.B + amount);
                if (failBeforeCommit) throw new InvalidOperationException("simulated failure");
                state = next; // Publish the entire new state while holding the lock.
            }
        }
        public string Balances() { lock (gate) return $"{state.A},{state.B}"; }
    }
}
