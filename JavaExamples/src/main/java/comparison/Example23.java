package comparison;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.math.*;
import java.time.*;
import java.util.regex.*;
import java.lang.annotation.*;

// 23-serialization: XML parsing and serialization boundaries
// Read lessons/23-serialization.md, then compare the matching source in the other project.
final class Example23 {
    static void run() throws Exception {
        var factory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setAttribute(javax.xml.XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(javax.xml.XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        var document = factory.newDocumentBuilder().parse(new ByteArrayInputStream(
            "<order id=\"42\"><customer>Henrique</customer></order>".getBytes(StandardCharsets.UTF_8)));
        var element = document.getDocumentElement();
        say("id: " + element.getAttribute("id"));
        say("customer: " + element.getElementsByTagName("customer").item(0).getTextContent());
    }
    static void say(Object value) { System.out.println(value); }

}
