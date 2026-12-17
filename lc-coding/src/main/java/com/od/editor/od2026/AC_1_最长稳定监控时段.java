package com.od.editor.od2026;

/**
 * 最长稳定监控时段。
 *
 * <p>问题：给定长度为 n 的状态字符串 s，每个字符为 A 到 F，表示每秒服务器状态码。
 * 稳定时段是一段连续区间，区间内所有字符相同。允许最多 k 次人工修正，
 * 每次修正可把任意一秒的状态改为任意其他状态。求修正后能得到的最长稳定时段长度。</p>
 *
 * <p>算法：文件提供五种实现。①枚举 A 到 F 六种目标字符，对每种目标做一次滑动窗口，
 * 窗口中非目标字符数即修正次数；②枚举所有左右端点并统计 6 种字符出现次数；
 * ③单次滑动窗口，维护窗口内最大字符频次，满足“长度 - 最大频次 &lt;= k”；
 * ④对每种目标字符建前缀计数，二分答案长度并检查是否存在合法窗口；
 * ⑤对每种目标字符做 DP，dp[j] 表示以当前位置结尾、恰好 j 次修正的最长窗口。</p>
 *
 * <p>复杂度：方法1 O(n) / O(1)，方法2 O(n^2) / O(1)，方法3 O(n) / O(1)，
 * 方法4 O(n log n) / O(n)，方法5 O(n*k) / O(k)。目标字符种类数 6 为常数。</p>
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
        int actual1 = solution.longestStablePeriod(s, k);
        int actual2 = solution.longestStablePeriod2(s, k);
        int actual3 = solution.longestStablePeriod3(s, k);
        int actual4 = solution.longestStablePeriod4(s, k);
        int actual5 = solution.longestStablePeriod5(s, k);
        if (actual1 != expected || actual2 != expected || actual3 != expected
                || actual4 != expected || actual5 != expected) {
            throw new AssertionError("s=" + s
                    + ", k=" + k
                    + ", expected=" + expected
                    + ", actual1=" + actual1
                    + ", actual2=" + actual2
                    + ", actual3=" + actual3
                    + ", actual4=" + actual4
                    + ", actual5=" + actual5);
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

        /**
         * 单次滑动窗口：不枚举目标字符，只维护窗口内 6 种字符的计数。
         * 当“窗口长度 - 最大频次 > k”时收缩左边界。
         *
         * @param s 状态字符串
         * @param k 最多允许修正次数
         * @return 最长稳定时段长度
         */
        public int longestStablePeriod3(String s, int k) {
            if (s == null || s.length() == 0 || k < 0) {
                return 0;
            }
            int n = s.length();
            if (k >= n) {
                return n;
            }

            int[] cnt = new int[6];
            int left = 0;
            int ans = 0;
            for (int right = 0; right < n; right++) {
                cnt[s.charAt(right) - 'A']++;
                while (right - left + 1 - maxCount(cnt) > k) {
                    cnt[s.charAt(left) - 'A']--;
                    left++;
                }
                ans = Math.max(ans, right - left + 1);
            }
            return ans;
        }

        private int maxCount(int[] cnt) {
            int max = 0;
            for (int c : cnt) {
                max = Math.max(max, c);
            }
            return max;
        }

        /**
         * 前缀计数 + 二分答案：对每种目标字符建前缀计数，
         * 二分窗口长度 len，检查是否存在长度 len 的窗口使修正次数不超过 k。
         *
         * @param s 状态字符串
         * @param k 最多允许修正次数
         * @return 最长稳定时段长度
         */
        public int longestStablePeriod4(String s, int k) {
            if (s == null || s.length() == 0 || k < 0) {
                return 0;
            }
            int n = s.length();
            if (k >= n) {
                return n;
            }

            int[][] prefix = new int[6][n + 1];
            for (int i = 0; i < n; i++) {
                for (int c = 0; c < 6; c++) {
                    prefix[c][i + 1] = prefix[c][i];
                }
                prefix[s.charAt(i) - 'A'][i + 1]++;
            }

            int ans = 0;
            for (int c = 0; c < 6; c++) {
                int lo = ans + 1;
                int hi = n;
                while (lo <= hi) {
                    int mid = (lo + hi) / 2;
                    if (existsWindow(prefix, c, mid, n, k)) {
                        ans = Math.max(ans, mid);
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
            }
            return ans;
        }

        private boolean existsWindow(int[][] prefix, int c, int len, int n, int k) {
            int need = len - k;
            if (need <= 0) {
                return true;
            }
            for (int left = 0; left + len <= n; left++) {
                int count = prefix[c][left + len] - prefix[c][left];
                if (count >= need) {
                    return true;
                }
            }
            return false;
        }

        /**
         * DP：对每种目标字符，dp[j] 表示以当前位置结尾、恰好 j 次修正的最长窗口长度。
         * 当前字符匹配目标时所有状态加一；不匹配时只能从 j-1 状态转移而来。
         *
         * @param s 状态字符串
         * @param k 最多允许修正次数
         * @return 最长稳定时段长度
         */
        public int longestStablePeriod5(String s, int k) {
            if (s == null || s.length() == 0 || k < 0) {
                return 0;
            }
            int n = s.length();
            if (k >= n) {
                return n;
            }

            int ans = 0;
            for (int target = 0; target < 6; target++) {
                char tc = (char) ('A' + target);
                int[] dp = new int[k + 1];
                for (int i = 0; i < n; i++) {
                    int[] next = new int[k + 1];
                    if (s.charAt(i) == tc) {
                        for (int j = 0; j <= k; j++) {
                            next[j] = dp[j] + 1;
                        }
                    } else {
                        for (int j = 1; j <= k; j++) {
                            next[j] = dp[j - 1] + 1;
                        }
                    }
                    for (int j = 0; j <= k; j++) {
                        ans = Math.max(ans, next[j]);
                    }
                    dp = next;
                }
            }
            return ans;
        }

    }
}
