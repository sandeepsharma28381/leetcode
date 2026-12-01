class Solution {
    public ListNode reverseList(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();

        ListNode ptr = head;
        while (ptr != null) {
            arr.add(ptr.val);
            ptr = ptr.next;
        }

        Collections.reverse(arr);
        ptr = head;

        for (int i = 0; i < arr.size(); i++) {
            ptr.val = arr.get(i);
            ptr = ptr.next;
        }

        return head;
    }
}