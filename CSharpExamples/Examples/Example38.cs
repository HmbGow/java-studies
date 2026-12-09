// 38-http: Real HTTP calls against a local test server
// Read lessons/38-http.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example38 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var listener = new System.Net.Sockets.TcpListener(System.Net.IPAddress.Loopback, 0);
        listener.Start();
        try {
            int port = ((System.Net.IPEndPoint)listener.LocalEndpoint).Port;
            var server = ServeOnceAsync(listener);
            using var client = new HttpClient { Timeout = TimeSpan.FromSeconds(5) };
            using var response = await client.GetAsync($"http://127.0.0.1:{port}/orders/42");
            response.EnsureSuccessStatusCode();
            Say($"status: {(int)response.StatusCode}");
            Say(await response.Content.ReadAsStringAsync());
            await server;
        } finally { listener.Stop(); }
    }
    static void Say(object value) => Console.WriteLine(value);
    static async Task ServeOnceAsync(System.Net.Sockets.TcpListener listener) {
        using var timeout = new CancellationTokenSource(TimeSpan.FromSeconds(5));
        using var connection = await listener.AcceptTcpClientAsync(timeout.Token);
        await using var stream = connection.GetStream();
        using var reader = new StreamReader(stream, Encoding.ASCII, leaveOpen: true);
        while (!string.IsNullOrEmpty(await reader.ReadLineAsync(timeout.Token))) { }
        byte[] body = Encoding.UTF8.GetBytes("order: 42");
        byte[] headers = Encoding.ASCII.GetBytes($"HTTP/1.1 200 OK\r\nContent-Length: {body.Length}\r\nConnection: close\r\n\r\n");
        await stream.WriteAsync(headers, timeout.Token);
        await stream.WriteAsync(body, timeout.Token);
    }
}
