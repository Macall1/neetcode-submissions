from collections import Counter
class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        s_counts = Counter(s)
        t_counts = Counter(t)
        for key in s_counts:
            if s_counts[key] != t_counts[key]:
                return False
        return True
        

        