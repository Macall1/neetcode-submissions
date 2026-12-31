class Solution:
    def canJump(self, nums: List[int]) -> bool:
        """44
        check whether we can jump to the last element
        brute force would be to check all the possibility in the nums
        How can it be optimal
        Start from last element see if there is any prev element that can jump to the last, and from that index check if any previous nums[i] can also jump to there
        """
        r = len(nums) - 1
        i = r
        while r > 0 and i >= 0:
            if nums[i] + i >= r:
                r = i
            i -= 1
        return r == 0
        