from collections import Counter
class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        counts = Counter(nums)
        arr = []
        for key, value in counts.items():
            arr.append([value, key])
        arr.sort(key=lambda x: x[0])
        res = []
        while len(res) < k:
            res.append(arr.pop()[1])
        return res
        
        