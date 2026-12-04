//给定一个排序链表，删除所有重复的元素，使得每个元素只出现一次。 
//
// 示例 1: 
//
// 输入: 1->1->2
//输出: 1->2
// 
//
// 示例 2: 
//
// 输入: 1->1->2->3->3
//输出: 1->2->3 
// Related Topics 链表

package leetcode.editor.cn;

import leetcode.editor.cn.Bean.ListNode;

/**
 * 删除排序链表中的重复元素
 *
 * @author YY
 */
public class P83RemoveDuplicatesFromSortedList {
    public static void main(String[] args) {
        Solution sloution = new P83RemoveDuplicatesFromSortedList().new Solution();
        sloution.deleteDuplicates(new ListNode(1, new ListNode(1, new ListNode(3))));
    }

    //leetcode submit region begin(Prohibit modification and deletion)

    /**
     * Definition for singly-linked list.
     * public class ListNode {
     * int val;
     * ListNode next;
     * ListNode(int x) { val = x; }
     * }
     */
    class Solution {
        public ListNode deleteDuplicates(ListNode head) {
            ListNode cur = head;
            while (cur != null && cur.next != null) {
                if (cur.val == cur.next.val) {
                    // 只是跳过重复节点，改变链表连接关系，但是cur不会后移。
                    cur.next = cur.next.next;
                } else {
                    // cur 后移
                    cur = cur.next;
                }
            }
            return head;

        }
    }
//leetcode submit region end(Prohibit modification and deletion)


}