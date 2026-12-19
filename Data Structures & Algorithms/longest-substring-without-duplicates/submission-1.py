class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        next_start = {}  # char -> index just past its last occurrence
        left = best = 0

        for right, c in enumerate(s):
            left = max(left, next_start.get(c, 0))
            best = max(best, right - left + 1)
            next_start[c] = right + 1

        return best