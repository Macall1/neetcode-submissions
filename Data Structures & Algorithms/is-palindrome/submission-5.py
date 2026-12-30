class Solution:
    def isPalindrome(self, s: str) -> bool:
        a = s.replace(" ","")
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
            elif a[i].lower() != a[j].lower():
                return False
            i += 1
            j -= 1

        return True


            



        