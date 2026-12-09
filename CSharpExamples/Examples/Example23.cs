// 23-serialization: XML parsing and serialization boundaries
// Read lessons/23-serialization.md, then compare the matching source in the other project.
namespace Comparison;

internal static class Example23 {
    // async entry point allows every example to share one runner.
    public static async Task Run() {
        await Task.CompletedTask;
        var element = XElement.Parse("<order id=\"42\"><customer>Henrique</customer></order>");
        Say($"id: {(int)element.Attribute("id")!}");
        Say($"customer: {(string)element.Element("customer")!}");
    }
    static void Say(object value) => Console.WriteLine(value);

}
