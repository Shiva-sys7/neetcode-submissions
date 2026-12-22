class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        fast = dummy
        slow = dummy

        # move fast n + 1 steps ahead so the gap between the pointers is n nodes
        for _ in range(n + 1):
            fast = fast.next

        # move both until fast falls off the end
        while fast:
            fast = fast.next
            slow = slow.next

        # slow is now just before the node to delete
        slow.next = slow.next.next
        return dummy.next