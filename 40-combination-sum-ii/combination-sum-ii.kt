class Solution {
    fun combinationSum2(candidates: IntArray, target: Int): List<List<Int>> {
        val results = mutableListOf<List<Int>>()
        val current = mutableListOf<Int>()
        candidates.sort()

        fun formCurrent(start: Int, currentSum: Int) {
            if (currentSum == target) {
                results.add(current.toList())
                return
            }

            for (i in start until candidates.size) {
                if (i > start && candidates[i] == candidates[i - 1]) continue

                if (currentSum + candidates[i] > target) break

                current.add(candidates[i])
                formCurrent(i + 1, currentSum + candidates[i])
                current.removeAt(current.lastIndex)
            }
        }

        formCurrent(0, 0)

        return results
    }
}