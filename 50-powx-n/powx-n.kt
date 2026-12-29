class Solution {
    fun myPow(x: Double, n: Int): Double {
        var exp = n.toLong()
        val isNegative = exp < 0L
        if (isNegative) {
            exp = -exp
        }

        var result = 1.0

        fun shift(remainingExp: Long) {
            if (remainingExp == 0L) return

            var chunk = 1L
            var chunkBase = x
            while (chunk <= remainingExp / 2L) {
                chunk = chunk shl 1
                chunkBase *= chunkBase
            }

            result *= chunkBase
            shift(remainingExp - chunk)
        }

        shift(exp)
        return if (isNegative) 1.0 / result else result
    }
}
