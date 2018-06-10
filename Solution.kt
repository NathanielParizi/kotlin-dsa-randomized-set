import kotlin.random.Random

class RandomizedSet(private val rng: Random = Random.Default) {
    private val values = ArrayList<Int>()
    private val index = HashMap<Int,Int>()
    fun insert(x: Int): Boolean {
        if (x in index) return false
        index[x] = values.size
        values.add(x)
        return true
    }
    fun remove(x: Int): Boolean {
        val hole = index.remove(x) ?: return false
        if (hole != values.lastIndex) {
            val moved = values.last()
            values[hole] = moved
            index[moved] = hole
        }
        values.removeAt(values.lastIndex)
        return true
    }
    fun getRandom() = values.random(rng)
}

fun main() {
    val s = RandomizedSet()
    s.insert(5); s.insert(9); s.remove(5)
    println(s.getRandom())
}
