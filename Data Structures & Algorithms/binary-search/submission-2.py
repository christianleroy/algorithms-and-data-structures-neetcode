class Solution:
    def search(self, nums: List[int], target: int) -> int:
        return self.bst(0, len(nums) - 1, target, nums)

    def bst(self, start: int, end: int, target: int, nums: List[int]):
        if start == end:
            return end if nums[end] == target else -1
        
        mid = (start + end) // 2

        if nums[mid] == target:
            return mid
        elif target < nums[mid]:
            return self.bst(start, mid, target, nums)
        else:
            return self.bst(mid + 1, end, target, nums)