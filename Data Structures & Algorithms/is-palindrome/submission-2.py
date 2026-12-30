class Solution:
    def isPalindrome(self, s: str) -> bool:
        a = s.replace(" ","").lower()
        j = len(a) - 1
        i = 0
        print(a)
        while(i < j):
            if not a[i].isalnum():
                i += 1
                continue
            elif not a[j].isalnum():
                j -= 1
                continue
            elif a[i] != a[j]:
                return False
            i += 1
            j -= 1

        return True


            



        