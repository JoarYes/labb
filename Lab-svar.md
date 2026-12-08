# Del 1
Sammanfattat svar av AI: \
`Jsoup.parse(String)` tolkar strängen som HTML och returnerar ett `Document`-objekt — det gör ingen nätverksförfrågan. I projektets kod är anropskedjan:

```
Jsoup.parse(html)
  → Parser.parse(html, "")
  → HtmlTreeBuilder.parse(StringReader, baseUri, Parser)
  → TreeBuilder.runParser()
  → Document
```
1. AI:n gav ett korrekt svar, vilka klasser som används, vilka funktioner och dess funktionallitet var korrekt från en ganska kort granskning. 

Source: org/jsoup/Jsoup.java, parser/Parser.java:280, parser/HtmlTreeBuilder.java, parser/TreeBuilder.java

\
Sammanfattat svar av AI: \
Alltså är `Node` och `LeafNode` abstrakta; de övriga uppräknade klasserna är konkreta. `LeafNode` är en gemensam basklass för noder som inte har egna barn, till exempel text, kommentarer och deklarationer. Den delar implementation för deras värde och attribut; en `LeafNode` kan fortfarande själv finnas som barn till en annan nod. 
2. AI:n fick allt rätt, vilka klasser som anväder node/leafnode direkt eller indirekt och förklarade vad LeafNode är till för.

Source: org/jsoup/nodes/Node.java, LeafNode.java, Document.java, Comment.java, XmlDeclaration.java etc.

\
Sammanfattat svar av AI: \
`NodeVisitor` är ett gränssnitt i jsoup för att besöka noderna i ett DOM-träd. Vid en djupen-först-genomgång anropas `head(node, depth)` när en nod nås och `tail(node, depth)` efter att nodens barn har besökts.
3. AI:n förklarade vad NodeVisitor gör och att FormattingVisitor använder sig utav NodeVisitor vilket är rätt

Source: org/jsoup/select/NodeVisitor.java:50, :63, select/NodeTraversor.java, examples/HtmlToPlainText.java:70

\
\
**Klassdiagram** (org.jsoup.internal) \
AI:n kunde slutföra uppgiften och gjorde ett diagram i plantuml format. Den gav ett någorlunda bra diagram men verkar lämna ut några statiska variabler i vissa klasser och visar inte extends/includes av användning av externa klasser vilket kan möjligtvis vara ett prompt fel

# Del 2
Uppgift 1 

AI:n lyckades utföra uppgiften på första försöket och testfallen fungerade bra. Inga extra variabler skapades så säkerheten äventyrades inte.

Uppgift 2

AI:n lyckades med uppgiften på första försöket, funktionaliteten fungerar som förfrågat och säkerheten kompromissas inte

# Reflektion

1. I mitt fall gjorde AI:n inga fel alls, kan vara något att hålla koll på vid större ändringar men så länge prompten är tydlig gör AI:n ett väldigt bra jobb för sig
2. Jag gick igenom funktionaliteten som den hade implementerat själv och jag hade också gjort testerna för att få ett hum om att det fungerade någorlunda innan jag grävde djupare i koden
3. I princip allt som vi har lärt oss, även om AI:n kan göra väldigt bra ifrån sig finns det alltid en chans att den gör ett fel, och om man inte kan förstå koden den har gjort kan man inte heller prompta en fix till den