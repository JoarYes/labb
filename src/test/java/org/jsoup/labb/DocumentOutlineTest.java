package org.jsoup.labb;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocumentOutlineTest {
    Document doc = new Document("<html><body></body></html>", "");
    Element card = doc.body().appendElement("div").addClass("card");
    @BeforeEach
    void hello() {
        card.appendElement("h1").text("Hello");
        card.appendElement("h2").text("World");
        card.appendElement("p").text("This should not be visible");
        card.appendElement("h3").text("Test");
    }
    @Test
    void justTestTheOutlineMethod()
    {
        assertEquals("Hello\n  World\n    Test", doc.outline());
    }
}
