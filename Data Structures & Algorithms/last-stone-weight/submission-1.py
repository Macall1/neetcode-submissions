class Solution:
    def lastStoneWeight(self, stones: List[int]) -> int:
        """11
        sort them
        n log n
        start from the n - 1 and n - 2
        if equals move to next 2
        if x < y add the element?
        do two heaviest stones matter?
        """
        heapq.heapify_max(stones)
        while len(stones) > 1:
            y = heapq.heappop_max(stones)
            x = heapq.heappop_max(stones)
            if x < y:
                heapq.heappush_max(stones, y-x)
        if not stones:
            return 0
        return stones[0]
        

        