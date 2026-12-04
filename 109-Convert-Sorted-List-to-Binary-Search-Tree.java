class Solution {
    public TreeNode sortedListToBST(ListNode head){
        if(head==null) return null;
        if(head.next==null) return new TreeNode(head.val);
        ListNode s=head,f=head,prev=null;
        while(f!=null&&f.next!=null){prev=s;s=s.next;f=f.next.next;}
        prev.next=null;
        TreeNode root=new TreeNode(s.val);
        root.left=sortedListToBST(head);
        root.right=sortedListToBST(s.next);
        return root;
    }
}