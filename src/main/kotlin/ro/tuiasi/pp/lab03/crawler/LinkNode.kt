package ro.tuiasi.pp.lab03.crawler


class LinkNode(val url: String) {
    val children = mutableListOf<LinkNode>()

    fun addChild(node: LinkNode) {
        children.add(node)
    }
}