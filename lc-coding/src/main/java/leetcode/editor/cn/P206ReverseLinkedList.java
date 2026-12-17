package leetcode.editor.cn;

// 反转链表
//给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
//
// 
// 
// 
// 
// 
//
// 示例 1： 
// 
// 
//输入：head = [1,2,3,4,5]
//输出：[5,4,3,2,1]
// 
//
// 示例 2： 
// 
// 
//输入：head = [1,2]
//输出：[2,1]
// 
//
// 示例 3： 
//
// 
//输入：head = []
//输出：[]
// 
//
// 
//
// 提示： 
//
// 
// 链表中节点的数目范围是 [0, 5000] 
// -5000 <= Node.val <= 5000 
// 
//
// 
//
// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？ 
//
// Related Topics 递归 链表 👍 4225 👎 0


import leetcode.editor.cn.Bean.ListNode;

public class P206ReverseLinkedList {

    public static void main(String[] args) {
        Solution solution = new P206ReverseLinkedList().new Solution();
        solution.reverseList(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))));
    }

    //leetcode submit region begin(Prohibit modification and deletion)

    /**
     * Definition for singly-linked list.
     * public class ListNode {
     * int val;
     * ListNode next;
     * ListNode() {}
     * ListNode(int val) { this.val = val; }
     * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     * }
     */
    class Solution {
        /**
         * 横向搜索
         *
         * @param head
         * @return
         */
        public ListNode reverseList(ListNode head) {
            if (head == null) {
                return head;
            }

            ListNode pre = null;
            ListNode cur = head;
            while (cur != null) {
                ListNode next = cur.next; // 保存正确的下一个节点
                cur.next = pre; // 交换
                pre = cur; // 交换
                cur = next; // 节点右移
            }
            return pre;
        }

        /**
         * 以链表1->2->3->4->5举例
         *
         * @param head
         * @return
         */
        public ListNode reverseList2(ListNode head) {
            return dp(head);
        }

        ListNode dp(ListNode head) {
            if (head == null || head.next == null) {
            /*
                直到当前节点的下一个节点为空时返回当前节点
                由于5没有下一个节点了，所以此处返回节点5
             */
                return head;
            }
            //递归传入下一个节点，目的是为了到达最后一个节点
            ListNode newHead = dp(head.next);
                /*
            第一轮出栈，head为5，head.next为空，返回5
            第二轮出栈，head为4，head.next为5，执行head.next.next=head也就是5.next=4，
                      把当前节点的子节点的子节点指向当前节点
                      此时链表为1->2->3->4<->5，由于4与5互相指向，所以此处要断开4.next=null
                      此时链表为1->2->3->4<-5
                      返回节点5
            第三轮出栈，head为3，head.next为4，执行head.next.next=head也就是4.next=3，
                      此时链表为1->2->3<->4<-5，由于3与4互相指向，所以此处要断开3.next=null
                      此时链表为1->2->3<-4<-5
                      返回节点5
            第四轮出栈，head为2，head.next为3，执行head.next.next=head也就是3.next=2，
                      此时链表为1->2<->3<-4<-5，由于2与3互相指向，所以此处要断开2.next=null
                      此时链表为1->2<-3<-4<-5
                      返回节点5
            第五轮出栈，head为1，head.next为2，执行head.next.next=head也就是2.next=1，
                      此时链表为1<->2<-3<-4<-5，由于1与2互相指向，所以此处要断开1.next=null
                      此时链表为1<-2<-3<-4<-5
                      返回节点5
            出栈完成，最终头节点5->4->3->2->1
         */
            head.next.next = head;
            head.next = null;
            return newHead;
        }


        public ListNode reverseList3(ListNode head) {
            ListNode ans = null;
            for (ListNode x = head; x != null; x = x.next) {
                ans = new ListNode(x.val, ans);
            }
            return ans;
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}