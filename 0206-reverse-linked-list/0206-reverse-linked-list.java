class Solution {
  public ListNode reverseList(ListNode head) {
    // if (head == null || head.next == null)
    //   return head;

    // ListNode newHead = reverseList(head.next);
    // head.next.next = head;
    // head.next = null;
    // return newHead;
    ListNode curr=head;
    ListNode prev=null;
    while(curr!=null){
        ListNode ahead=curr.next;
        curr.next=prev;
        prev=curr;
        curr=ahead;
    }
    return prev;

  }
}