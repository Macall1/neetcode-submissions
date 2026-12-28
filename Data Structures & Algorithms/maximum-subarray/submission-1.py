class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        curSum, MaxSum = 0, nums[0]
        for num in nums:
            if curSum < 0:
                curSum = 0
            curSum += num
            MaxSum = max(MaxSum, curSum)
        return MaxSum