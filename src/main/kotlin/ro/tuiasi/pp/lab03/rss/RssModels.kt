package ro.tuiasi.pp.lab03.rss


data class RssItem(
    val title: String,
    val link: String,
    val description: String,
    val pubDate: String
)