class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:


     if len(set(nums))!= len(nums):
          return True
     
     countS={}

     for i in range(len(nums)):

          countS[nums[i]]=1 + countS.get(nums[i],0)

     return False
     


