object PangramBitmask {
    fun isPangram(s: String): Boolean {
        var mask = 0
        for (ch in s) {
            when (ch) {
                in 'a'..'z' -> mask = mask or (1 shl (ch - 'a'))
                in 'A'..'Z' -> mask = mask or (1 shl (ch - 'A'))
            }
        }
        return mask == (1 shl 26) - 1
    }

    @JvmStatic
    fun main(args: Array<String>) {
        val s = "The quick brown fox jumps over the lazy dog"
        println(isPangram(s))
    }
}
