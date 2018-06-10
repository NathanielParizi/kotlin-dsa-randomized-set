object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        val s = RandomizedSet()
        check(s.insert(5) && !s.insert(5) && s.insert(9))
        check(s.remove(5) && !s.remove(5) && s.getRandom() == 9)
        check(s.remove(9) && runCatching { s.getRandom() }.isFailure)
        println("Tests passed")
    }
}
