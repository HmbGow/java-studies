// 22-files: UTF-8 files and cleanup
// Read lessons/22-files.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example22 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        string path = Path.GetTempFileName();
        try {
            await File.WriteAllTextAsync(path, "Java\nC#\n", Encoding.UTF8);
            var lines = await File.ReadAllLinesAsync(path, Encoding.UTF8);
            Say($"lines: {lines.Length}");
        } finally { File.Delete(path); }
    }
    static void Say(object value) => Console.WriteLine(value);

}
