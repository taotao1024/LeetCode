package com.od.editor.od2026;

/**
 * 最长稳定监控时段。
 *
 * <p>问题：给定长度为 n 的状态字符串 s，每个字符为 A 到 F，表示每秒服务器状态码。
 * 稳定时段是一段连续区间，区间内所有字符相同。允许最多 k 次人工修正，
 * 每次修正可把任意一秒的状态改为任意其他状态。求修正后能得到的最长稳定时段长度。</p>
 *
 * <p>算法：枚举目标 + 滑动窗口。最终稳定状态只可能是 A 到 F 六种字符之一。
 * 对每种目标字符，用双指针维护一个连续窗口，窗口中不等于目标字符的数量就是所需修正次数。
 * 右端点每加入一个字符，若不等于目标则修正次数加一；若修正次数超过 k，
 * 则不断移动左端点，并在移出非目标字符时减少修正次数。窗口合法时用其长度更新答案。</p>
 *
 * <p>复杂度：目标字符固定 6 种，每种目标扫描一次字符串。
 * 时间复杂度 O(6 * n) = O(n)，空间复杂度 O(1)。</p>
 */
public class AC_1_最长稳定监控时段 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, "AABABB", 1, 4);
        check(solution, "ABAB", 2, 4);
        check(solution, "ABAB", 1, 3);
        check(solution, "AAAA", 0, 4);
        check(solution, "AABBCC", 0, 2);
        check(solution, "ABCDEF", 2, 3);
        check(solution, "ABCDEF", 6, 6);
        check(solution, "", 1, 0);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, String s, int k, int expected) {
        int actual = solution.longestStablePeriod2(s, k);
        if (actual != expected) {
            throw new AssertionError("s=" + s
                    + ", k=" + k
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    static class Solution {
        /**
         * 返回最多 k 次修正后能得到的最长稳定时段长度。
         *
         * @param s 状态字符串，字符范围为 A 到 F
         * @param k 最多允许修正次数
         * @return 最长稳定时段长度
         */
        public int longestStablePeriod(String s, int k) {
            if (s == null || s.length() == 0 || k < 0) {
                return 0;
            }

            int n = s.length();
            if (k >= n) {
                return n;
            }

            int answer = 0;

            // 最终稳定状态只可能是 A 到 F
            for (char target = 'A'; target <= 'F'; target++) {
                int left = 0;
                int changes = 0;

                // 右端点向右扩展窗口
                for (int right = 0; right < n; right++) {
                    if (s.charAt(right) != target) {
                        changes++;
                    }

                    // 修正次数超预算时，缩小左边界
                    while (changes > k) {
                        if (s.charAt(left) != target) {
                            changes--;
                        }
                        left++;
                    }

                    answer = Math.max(answer, right - left + 1);
                }
            }

            return answer;
        }

        public int longestStablePeriod2(String s, int k) {
            if (s == null || s.length() == 0 || k < 0) {
                return 0;
            }

            int n = s.length();
            int ans = 0;

            for (int left = 0; left < n; left++) {
                int[] count = new int[6];

                for (int right = left; right < n; right++) {
                    count[s.charAt(right) - 'A']++;

                    int maxCount = 0;
                    for (int c : count) {
                        maxCount = Math.max(maxCount, c);
                    }

                    int changes = right - left + 1 - maxCount;

                    if (changes <= k) {
                        ans = Math.max(ans, right - left + 1);
                    }
                }
            }

            return ans;
        }

    }
}
