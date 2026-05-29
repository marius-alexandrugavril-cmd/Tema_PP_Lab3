package ro.tuiasi.pp.lab03.ebook


class Ebook private constructor(
    val title: String,
    val author: String,
    val content: String,
    val format: String
) {


    data class Builder(
        var title: String = "Unknown Title",
        var author: String = "Unknown Author",
        var content: String = "",
        var format: String = "EPUB" // Format default
    ) {
        fun title(title: String) = apply { this.title = title }
        fun author(author: String) = apply { this.author = author }
        fun content(content: String) = apply { this.content = content }
        fun format(format: String) = apply { this.format = format }

        fun build() = Ebook(title, author, content, format)
    }

    override fun toString(): String {
        return "Ebook(title='$title', author='$author', format='$format')"
    }
}