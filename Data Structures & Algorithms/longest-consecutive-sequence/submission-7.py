class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        tab = set(nums)
        best = 0
        for i in tab:
            if (i-1) not in tab:
                curr = 1
                while (i + curr) in tab:
                    curr += 1
                best = max(best, curr)
        return best