class Solution:
    def moveZeroes(self, nums: list[int]) -> None:
        j = 0
        for i in range(len(nums)):
            if nums[i] != 0:
                nums[j] , nums[i] = nums[i] , nums[j]
                j = j + 1
        """
        Do not return anything, modify nums in-place instead.
        """
        