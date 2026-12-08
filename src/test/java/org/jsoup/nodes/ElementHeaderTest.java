package org.jsoup.nodes;

import org.jsoup.Jsoup;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ElementHeaderTest {
    @Test
    void generalUsageOfHeadingLevel()
    {
        Document doc = Jsoup.parse("<html><body></body></html>");

        Element card = doc.body().appendElement("div").addClass("card");
        card.appendElement("h2").text("Hello");
        card.appendElement("h1").text("Hello");
        card.appendElement("p").text("This is a new element.");

        assertEquals(2, card.headingLevel("h2"));
        assertEquals(1, card.headingLevel("H1"));
    }

    @Test
    void correctReturnForOtherThanHElements()
    {
        Document doc = Jsoup.parse("<html><body></body></html>");

        Element card = doc.body().appendElement("div").addClass("card");
        card.appendElement("h2").text("Hello");
        card.appendElement("h7").text("Hello");
        card.appendElement("p").text("This is a new element.");

        assertEquals(0, card.headingLevel("p"));
        assertNotEquals(7, card.headingLevel("h7"));
    }
}
