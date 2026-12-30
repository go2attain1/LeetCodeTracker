class Solution {
    fun searchRange(nums: IntArray, target: Int): IntArray {
        var first = -1
        var last = -1

        var left = 0
        var right = nums.lastIndex
        while (left <= right) {
            val mid = left + (right - left) / 2
            if (nums[mid] == target) first = mid
            if (nums[mid] >= target) right = mid - 1 else left = mid + 1
        }

        left = 0
        right = nums.lastIndex
        while (left <= right) {
            val mid = left + (right - left) / 2
            if (nums[mid] == target) last = mid
            if (nums[mid] <= target) left = mid + 1 else right = mid - 1
        }

        return intArrayOf(first, last)
    }
}