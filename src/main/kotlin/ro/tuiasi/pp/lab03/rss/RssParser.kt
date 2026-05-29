package ro.tuiasi.pp.lab03.rss

import org.jsoup.Jsoup
import org.jsoup.nodes.Document

class RssParser {


    fun parse(xmlContent: String): List<RssItem> {
        val doc: Document = Jsoup.parse(xmlContent, "", org.jsoup.parser.Parser.xmlParser())
        val items = mutableListOf<RssItem>()


        for (element in doc.select("item")) {
            val title = element.select("title").text()
            val link = element.select("link").text()
            val description = element.select("description").text()
            val pubDate = element.select("pubDate").text()

            items.add(RssItem(title, link, description, pubDate))
        }

        return items
    }
}