package leetcode.editor.cn;

import java.util.Arrays;

// 最长递增子序列
//给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。 
//
// 子序列 是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子
//序列。 
//
// 示例 1： 
//
// 
//输入：nums = [10,9,2,5,3,7,101,18]
//输出：4
//解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
// 
//
// 示例 2： 
//
// 
//输入：nums = [0,1,0,3,2,3]
//输出：4
// 
//
// 示例 3： 
//
// 
//输入：nums = [7,7,7,7,7,7,7]
//输出：1
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 2500 
// -10⁴ <= nums[i] <= 10⁴ 
// 
//
// 
//
// 进阶： 
//
// 
// 你能将算法的时间复杂度降低到 O(n log(n)) 吗? 
// 
//
// Related Topics 数组 二分查找 动态规划 最长上升子序列 👍 4344 👎 0

/**
 * [最长递增子序列](https://www.bilibili.com/video/BV1ub411Q7sB/?spm_id_from=333.337.search-card.all.click&vd_source=e6ff14c454e378aba18508320c5b7a05)
 */
public class P300LongestIncreasingSubsequence {

    public static void main(String[] args) {
        Solution solution = new P300LongestIncreasingSubsequence().new Solution();

        check(solution, new int[]{0, 1, 0, 3, 2, 3}, 4);
        check(solution, new int[]{10, 9, 2, 5, 3, 7, 101, 18}, 4);
        check(solution, new int[]{7, 7, 7, 7, 7, 7, 7}, 1);
        check(solution, new int[]{1}, 1);
        check(solution, new int[]{1, 2, 3, 4, 5}, 5);
        check(solution, new int[]{5, 4, 3, 2, 1}, 1);
        check(solution, new int[]{-1, 3, 4, 2, 5}, 4);
        check(solution, new int[]{3, 1, 2, 4}, 3);
        check(solution, new int[]{4, 2, 5, 3, 1, 6}, 3);

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] nums, int expected) {
        int actual = solution.lengthOfLIS(nums);
        int actual5 = solution.lengthOfLIS5(nums);
        int actual6 = solution.lengthOfLIS6(nums);
        if (actual != expected
                || actual5 != expected
                || actual6 != expected) {
            throw new AssertionError("expected=" + expected
                    + ", actual=" + actual
                    + ", nums=" + Arrays.toString(nums));
        }
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 从后往前的纯递归解法。
         *
         * <p>从数组末尾开始，对每个元素做“选 / 不选”两种决策。
         * 如果选择 nums[i]，它必须小于右侧已经选中的上一个元素 nums[prev]，
         * 这样才能保证最终得到的子序列是严格递增的。</p>
         *
         * <p>时间复杂度：O(2^n)，每个元素都有选或不选两种分支；<br>
         * 空间复杂度：O(n)，主要来自递归调用栈。</p>
         *
         * @param nums 整数数组
         * @return 最长严格递增子序列的长度
         */
        public int lengthOfLIS(int[] nums) {
            // prev = -1 表示右侧还没有选择任何元素
            return dfsFromBack(nums, nums.length - 1, -1);
        }

        /**
         * 从后往前递归搜索。
         *
         * @param nums 原数组
         * @param i    当前考虑的元素下标
         * @param prev 右侧已选中的上一个元素下标，-1 表示尚未选择
         * @return 在 nums[0..i] 范围内能构造出的最长递增子序列长度
         */
        private int dfsFromBack(int[] nums, int i, int prev) {
            // 所有元素都处理完了
            if (i < 0) {
                return 0;
            }

            // 决策 1：不选 nums[i]，prev 保持不变
            int notChoose = dfsFromBack(nums, i - 1, prev);

            int choose = 0;

            // 决策 2：选 nums[i]
            // prev == -1 表示右侧没元素， nums[i] 可以直接作为起点；
            // 否则 nums[i] 必须小于右侧已选元素，才能接在它前面。
            if (prev == -1 || nums[i] < nums[prev]) {
                choose = dfsFromBack(nums, i - 1, i) + 1;
            }

            // 返回“选 nums[i]”和“不选 nums[i]”两种方案中的最大值
            return Math.max(choose, notChoose);
        }


        /**
         * 从后往前的递归 + 记忆化解法。
         *
         * <p>相比 lengthOfLIS，增加二维 memo 记录已经计算过的状态，
         * 避免同一个 (i, prev) 被重复搜索。</p>
         *
         * <p>状态：memo[i][prev + 1]，其中 prev = -1 映射为下标 0。<br>
         * 时间复杂度：O(n^2)，状态数量约为 n * (n + 1)；<br>
         * 空间复杂度：O(n^2)，主要来自 memo 二维数组。</p>
         *
         * @param nums 整数数组
         * @return 最长严格递增子序列的长度
         */
        public int lengthOfLIS2(int[] nums) {
            // 空数组没有递增子序列，返回 0
            if (nums.length == 0) {
                return 0;
            }

            // memo[i][prev + 1] 表示 dfsFromBackMemo(i, prev) 的结果
            int[][] memo = new int[nums.length][nums.length + 1];

            // -1 表示该状态还没有计算过
            for (int[] row : memo) {
                Arrays.fill(row, -1);
            }

            // 从最后一个元素开始，右侧还没有选中元素，所以 prev = -1
            return dfsFromBackMemo(nums, nums.length - 1, -1, memo);
        }

        /**
         * 从后往前递归，并使用 memo 缓存状态结果。
         *
         * @param nums 原数组
         * @param i    当前考虑的元素下标
         * @param prev 右侧已选中的上一个元素下标，-1 表示尚未选择
         * @param memo 记忆化数组，-1 表示状态未计算
         * @return 在 nums[0..i] 范围内能构造出的最长递增子序列长度
         */
        private int dfsFromBackMemo(int[] nums, int i, int prev, int[][] memo) {
            // 所有元素都处理完了
            if (i < 0) {
                return 0;
            }

            // prev 可能是 -1，数组下标不能为负，因此整体 +1
            int prevIndex = prev + 1;

            // 如果该状态已经计算过，直接返回缓存结果
            if (memo[i][prevIndex] != -1) {
                return memo[i][prevIndex];
            }

            // 决策 1：不选 nums[i]
            int notChoose = dfsFromBackMemo(nums, i - 1, prev, memo);

            // 决策 2：选 nums[i]
            int choose = 0;

            // nums[i] 必须小于右侧已选元素，才能接在它前面
            if (prev == -1 || nums[i] < nums[prev]) {
                choose = dfsFromBackMemo(nums, i - 1, i, memo) + 1;
            }

            // 缓存当前状态的最优结果
            memo[i][prevIndex] = Math.max(choose, notChoose);
            return memo[i][prevIndex];
        }

        /**
         * 从前往后的纯递归解法。
         *
         * <p>dfsLift(i) 表示以 nums[i] 作为结尾时，能得到的最长递增子序列长度。
         * 为了求以 nums[i] 结尾的 LIS，需要枚举所有 j < i，
         * 并且要求 nums[j] < nums[i]。</p>
         *
         * <p>该版本没有记忆化，同一个 dfsLift(j) 可能被重复计算多次。<br>
         * 时间复杂度：最坏 O(2^n)；<br>
         * 空间复杂度：O(n)，来自递归调用栈。</p>
         *
         * @param nums 整数数组
         * @return 最长严格递增子序列的长度
         */
        public int lengthOfLIS3(int[] nums) {
            int ans = 1;

            // 最长递增子序列可能以任意位置结尾，因此对每个 i 都求一次
            for (int i = 0; i < nums.length; i++) {
                ans = Math.max(ans, dfsLift(nums, i));
            }

            return ans;
        }

        /**
         * 计算以 nums[i] 结尾的最长递增子序列长度。
         *
         * @param nums 原数组
         * @param i    当前作为结尾的元素下标
         * @return 以 nums[i] 结尾的最长严格递增子序列长度
         */
        private int dfsLift(int[] nums, int i) {
            // 至少包含 nums[i] 自己
            int best = 1;

            // 枚举所有可能的前驱位置 j
            for (int j = 0; j < i; j++) {
                // 严格递增要求 nums[j] < nums[i]
                if (nums[j] < nums[i]) {
                    best = Math.max(best, dfsLift(nums, j) + 1);
                }
            }

            return best;
        }

        /**
         * 从前往后的递归 + 记忆化解法。
         *
         * <p>memo[i] 表示以 nums[i] 结尾的最长递增子序列长度。
         * 每个 i 只会被真正计算一次，之后直接从 memo 中读取结果。</p>
         *
         * <p>时间复杂度：O(n^2)，每个状态 i 都会枚举 j < i；<br>
         * 空间复杂度：O(n)，memo 数组长度为 n，递归栈深度最大为 n。</p>
         *
         * @param nums 整数数组
         * @return 最长严格递增子序列的长度
         */
        public int lengthOfLIS4(int[] nums) {
            // memo[i] = -1 表示该状态还没有计算
            int[] memo = new int[nums.length];
            Arrays.fill(memo, -1);

            int ans = 1;

            // 最长递增子序列可能以任意位置结尾
            for (int i = 0; i < nums.length; i++) {
                ans = Math.max(ans, dfsLiftMemo(nums, i, memo));
            }

            return ans;
        }

        /**
         * 计算以 nums[i] 结尾的最长递增子序列长度，并使用 memo 缓存结果。
         *
         * @param nums 原数组
         * @param i    当前作为结尾的元素下标
         * @param memo 记忆化数组，memo[i] = -1 表示未计算
         * @return 以 nums[i] 结尾的最长严格递增子序列长度
         */
        private int dfsLiftMemo(int[] nums, int i, int[] memo) {
            // 命中缓存，直接返回
            if (memo[i] != -1) {
                return memo[i];
            }

            // 至少包含 nums[i] 自己
            int best = 1;

            // 枚举所有可能接在 nums[i] 前面的 nums[j]
            for (int j = 0; j < i; j++) {
                // 严格递增要求 nums[j] < nums[i]
                if (nums[j] < nums[i]) {
                    best = Math.max(best, dfsLiftMemo(nums, j, memo) + 1);
                }
            }

            // 写入缓存
            memo[i] = best;
            return best;
        }

        /**
         * 递推实现，也就是自底向上的动态规划写法。
         *
         * <p>状态定义：
         * dp[i] 表示以 nums[i] 作为结尾时，能够得到的最长严格递增子序列长度。</p>
         *
         * <p>初始化：
         * 每个元素自身都可以构成一个长度为 1 的递增子序列，
         * 所以所有 dp[i] 初始化为 1。</p>
         *
         * <p>状态转移：
         * 如果 j < i 且 nums[j] < nums[i]，
         * 说明 nums[i] 可以接在以 nums[j] 结尾的递增子序列后面，
         * 因此 dp[i] 可以从 dp[j] + 1 转移而来：</p>
         *
         * <pre>
         * dp[i] = max(dp[i], dp[j] + 1)
         * </pre>
         *
         * <p>最终答案：
         * 最长递增子序列可能以任意位置结尾，
         * 所以返回所有 dp[i] 中的最大值。</p>
         *
         * <p>时间复杂度：O(n^2)，外层枚举 i，内层枚举 i 之前的 j。<br>
         * 空间复杂度：O(n)，使用了长度为 n 的 dp 数组。</p>
         *
         * @param nums 整数数组
         * @return 最长严格递增子序列的长度
         */
        public int lengthOfLIS5(int[] nums) {
            // 空数组不存在递增子序列
            if (nums.length == 0) {
                return 0;
            }

            // dp[i] 表示以 nums[i] 结尾的最长严格递增子序列长度
            int[] dp = new int[nums.length];

            // 每个元素至少可以单独构成一个长度为 1 的递增子序列
            Arrays.fill(dp, 1);

            // 记录所有 dp[i] 中的最大值
            int ans = 1;

            // 从左到右计算 dp[i]，保证计算 dp[i] 时，dp[0..i-1] 已经算好
            for (int i = 0; i < nums.length; i++) {

                // 枚举 nums[i] 前面所有可能的前驱元素 nums[j]
                for (int j = 0; j < i; j++) {

                    // 严格递增要求 nums[j] < nums[i]
                    if (nums[j] < nums[i]) {

                        // 如果 nums[i] 接在 nums[j] 后面，
                        // 那么以 nums[i] 结尾的长度可以达到 dp[j] + 1
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    }
                }

                // 更新全局最大值
                ans = Math.max(ans, dp[i]);
            }

            return ans;
        }

        /**
         * 贪心 + 二分查找
         *
         * @param nums
         * @return
         */
        public int lengthOfLIS6(int[] nums) {
            int len = 1, n = nums.length;
            if (n == 0) {
                return 0;
            }
            int[] d = new int[n + 1];
            d[len] = nums[0];
            for (int i = 1; i < n; ++i) {
                if (nums[i] > d[len]) {
                    d[++len] = nums[i];
                } else {
                    // 如果找不到说明所有的数都比 nums[i] 大，此时要更新 d[1]，所以这里将 pos 设为 0
                    int l = 1, r = len, pos = 0;
                    while (l <= r) {
                        int mid = (l + r) >> 1;
                        if (d[mid] < nums[i]) {
                            pos = mid;
                            l = mid + 1;
                        } else {
                            r = mid - 1;
                        }
                    }
                    d[pos + 1] = nums[i];
                }
            }
            return len;
        }

    }
//leetcode submit region end(Prohibit modification and deletion)

}