from typing import List

class Solution:
    def combinationSum(self, nums: List[int], target: int) -> List[List[int]]:
        res = []
        nums.sort()  # Sort to enable early pruning

        def backtrack(start: int, current_path: List[int], remaining: int):
            if remaining == 0:
                res.append(current_path.copy())
                return

            for i in range(start, len(nums)):
                # Pruning: if the current number exceeds the remaining target, stop
                if nums[i] > remaining:
                    break
                
                # Choose nums[i]
                current_path.append(nums[i])
                
                # Pass `i` (not `i + 1`) because we can reuse the same element
                backtrack(i, current_path, remaining - nums[i])
                
                # Undo choice (backtrack)
                current_path.pop()

        backtrack(0, [], target)
        return res
