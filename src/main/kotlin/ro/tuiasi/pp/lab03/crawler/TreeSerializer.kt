package ro.tuiasi.pp.lab03.crawler

class TreeSerializer {

   
    fun serialize(root: LinkNode): String {
        val builder = StringBuilder()
        serializeRecursive(root, 0, builder)
        return builder.toString()
    }

    private fun serializeRecursive(node: LinkNode, depth: Int, builder: StringBuilder) {
        val indent = "    ".repeat(depth)
        builder.append("$indent|-- ${node.url}\n")

        for (child in node.children) {
            serializeRecursive(child, depth + 1, builder)
        }
    }
}