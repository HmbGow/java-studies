// 37-producer-consumer: Bounded channels and blocking queues
// Read lessons/37-producer-consumer.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example37 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var channel = Channel.CreateBounded<int>(2);
        var producer = ProduceAsync(channel.Writer);
        int sum = 0;
        await foreach (var item in channel.Reader.ReadAllAsync()) sum += item;
        await producer;
        Say($"sum: {sum}");
    }
    static void Say(object value) => Console.WriteLine(value);
    static async Task ProduceAsync(ChannelWriter<int> writer) {
        try { for (int i = 1; i <= 3; i++) await writer.WriteAsync(i); writer.TryComplete(); }
        catch (Exception ex) { writer.TryComplete(ex); throw; }
    }
}
