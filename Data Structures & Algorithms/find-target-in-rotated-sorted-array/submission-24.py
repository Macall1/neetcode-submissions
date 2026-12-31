class Solution:
    def search(self, nums: List[int], target: int) -> int:
        """
        Compare value of first and end element
        if first > end it is not sorted
        10

        """
        l = 0
        r  = len(nums) - 1
        while l < r:
            mid = (l + r) // 2
            if nums[mid] > nums[r]:
                l = mid + 1
            else:
                r = mid
            
        pivot = l
        def binarySearch(l, r, target):
            while l <= r:
                mid = (l+r) // 2
                if nums[mid] == target:
                    return mid
                elif nums[mid] > target:
                    r = mid - 1
                else:
                    l = mid + 1
            return -1
        result = binarySearch(0, pivot, target)
        if result != -1:
            return result
        return binarySearch(pivot, len(nums)-1,target)

        