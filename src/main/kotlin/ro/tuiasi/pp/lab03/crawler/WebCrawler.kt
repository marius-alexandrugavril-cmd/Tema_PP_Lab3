package ro.tuiasi.pp.lab03.crawler

import org.jsoup.Jsoup

class WebCrawler {


    fun crawl(startUrl: String, maxDepth: Int, maxLinksPerNode: Int = 3): LinkNode {
        val root = LinkNode(startUrl)
        val visited = mutableSetOf<String>()
        crawlRecursive(root, maxDepth, 0, visited, maxLinksPerNode)
        return root
    }

    private fun crawlRecursive(
        node: LinkNode,
        maxDepth: Int,
        currentDepth: Int,
        visited: MutableSet<String>,
        maxLinksPerNode: Int
    ) {
        if (currentDepth >= maxDepth || visited.contains(node.url)) return
        visited.add(node.url)

        try {
            val doc = Jsoup.connect(node.url).get()
            val links = doc.select("a[href]")


            for (link in links.take(maxLinksPerNode)) {
                val nextUrl = link.attr("abs:href")


                if (nextUrl.isNotEmpty() && nextUrl.startsWith("http")) {
                    val childNode = LinkNode(nextUrl)
                    node.addChild(childNode)


                    crawlRecursive(childNode, maxDepth, currentDepth + 1, visited, maxLinksPerNode)
                }
            }
        } catch (e: Exception) {

        }
    }
}