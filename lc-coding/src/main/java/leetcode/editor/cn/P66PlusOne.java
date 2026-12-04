//给定一个由整数组成的非空数组所表示的非负整数，在该数的基础上加一。 
//
// 最高位数字存放在数组的首位， 数组中每个元素只存储单个数字。 
//
// 你可以假设除了整数 0 之外，这个整数不会以零开头。 
//
// 示例 1: 
//
// 输入: [1,2,3]
//输出: [1,2,4]
//解释: 输入数组表示数字 123。
// 
//
// 示例 2: 
//
// 输入: [4,3,2,1]
//输出: [4,3,2,2]
//解释: 输入数组表示数字 4321。
// 
// Related Topics 数组

package leetcode.editor.cn;

import java.util.Stack;

/**
 * 加一
 *
 * @author YY
 */
public class P66PlusOne {
    public static void main(String[] args) {
        Solution sloution = new P66PlusOne().new Solution();
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public long calculateFlow(int[] flow, String expr) {
            // 字母 a 对应 flow[0]，b 对应 flow[1] ...
            Stack<Long> stack = new Stack<>();
            long curr = 0;
            int i = 0;
            int n = expr.length();

            while (i < n) {
                char c = expr.charAt(i);

                // 数字：读取完整倍数（1~99）
                if (Character.isDigit(c)) {
                    int num = 0;
                    while (i < n && Character.isDigit(expr.charAt(i))) {
                        num = num * 10 + (expr.charAt(i) - '0');
                        i++;
                    }
                    // 数字后面一定紧跟 [
                    // 保存当前层，进入括号
                    stack.push(curr);
                    stack.push((long) num);
                    curr = 0;
                    continue;
                }

                if (c == '[') {
                    // 省略倍数的情况：前面没有数字，默认倍数 1
                    stack.push(curr);
                    stack.push(1L);
                    curr = 0;
                    i++;
                } else if (c == ']') {
                    // 弹出倍数和上一层的累计值
                    long mult = stack.pop();
                    long prev = stack.pop();
                    curr = prev + mult * curr;
                    i++;
                } else {
                    // 小写字母：取对应基础流量，直接相加
                    int idx = c - 'a';
                    curr += flow[idx];
                    i++;
                }
            }
            return curr;
        }

        public int[] plusOne(int[] digits) {
            int len = digits.length;
            /**
             * 末尾遍历
             */
            for (int i = len - 1; i >= 0; i--) {
                digits[i]++;
                digits[i] %= 10;
                //
                if (digits[i] != 0) {
                    return digits;
                }
            }
            // 999 --> 1000
            digits = new int[len + 1];
            digits[0] = 1;
            return digits;
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)
}
