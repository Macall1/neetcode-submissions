from collections import Counter
class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        Counts = Counter(nums)
        for key in Counts:
            if Counts[key] > 1:
                return True
        return False
        