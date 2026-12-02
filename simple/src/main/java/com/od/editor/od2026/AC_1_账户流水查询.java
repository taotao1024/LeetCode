package com.od.editor.od2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 账户流水查询。
 * <p>
 * https://zhuanlan.zhihu.com/p/2109958817219978635
 * <p>问题：给定按时间顺序排列的账户操作流水，操作只有两种：存入和查询。
 * 对每次查询 x，返回从开户到当前为止，最早在哪一次操作之后账户余额首次达到或超过 x。
 * 如果始终没有达到，返回 -1。账户只有存入，没有取出。</p>
 *
 * <p>输入约定：operations 中每个元素为 {type, value}。
 * type = 1 表示存入，value 为存入金额；type = 2 表示查询，value 为查询金额 x。</p>
 *
 * <p>算法：由于只有存入操作，余额随存款次数单调不减。处理流水时维护已发生存款后的余额前缀数组，
 * 以及对应的存款操作下标。遇到查询时，在余额数组中二分查找第一个大于等于 x 的位置，
 * 找到则返回对应存款操作下标，否则返回 -1。返回下标按操作的自然顺序从 1 开始计数。</p>
 *
 * <p>复杂度：设操作总数 n，存款次数 d。时间复杂度 O(n log d)，空间复杂度 O(d + q)。</p>
 */
public class AC_1_账户流水查询 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution,
                new int[][]{{1, 10}, {2, 8}, {2, 10}, {1, 5}, {2, 12}, {2, 20}},
                new int[]{1, 1, 4, -1});

        check(solution,
                new int[][]{{2, 1}, {2, 5}},
                new int[]{-1, -1});

        check(solution,
                new int[][]{{2, 5}, {1, 5}, {2, 5}},
                new int[]{-1, 2});

        check(solution,
                new int[][]{{1, 3}, {1, 4}, {1, 5}, {2, 7}, {2, 12}, {2, 13}},
                new int[]{2, 3, -1});

        check(solution,
                new int[][]{{1, 100}, {2, 1}, {2, 100}, {2, 101}},
                new int[]{1, 1, -1});

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] operations, int[] expected) {
        List<Integer> result = solution.accountFlowQuery2(operations);
        int[] actual = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            actual[i] = result.get(i);
        }

        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("operations=" + Arrays.deepToString(operations)
                    + ", expected=" + Arrays.toString(expected)
                    + ", actual=" + Arrays.toString(actual));
        }
    }

    static class Solution {
        private static final int DEPOSIT = 1;
        private static final int QUERY = 2;

        /**
         * 返回每次查询对应的最早达到金额的操作下标。
         *
         * @param operations 操作流水，每个元素为 {type, value}
         * @return 每次查询的答案列表，未达到返回 -1
         */
        public List<Integer> accountFlowQuery(int[][] operations) {
            List<Integer> ans = new ArrayList<>();
            List<Long> balances = new ArrayList<>();
            List<Integer> depositOpIndices = new ArrayList<>();

            long balance = 0;
            for (int i = 0; i < operations.length; i++) {
                int type = operations[i][0];
                int value = operations[i][1];

                if (type == DEPOSIT) {
                    balance += value;
                    balances.add(balance);
                    depositOpIndices.add(i + 1);
                } else if (type == QUERY) {
                    int pos = lowerBound(balances, value);
                    ans.add(pos == balances.size() ? -1 : depositOpIndices.get(pos));
                }
            }

            return ans;
        }

        private int lowerBound(List<Long> balances, long target) {
            int left = 0;
            int right = balances.size();

            while (left < right) {
                int mid = left + (right - left) / 2;
                if (balances.get(mid) < target) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            return left;
        }

        /**
         * 返回每次查询对应的最早达到金额的操作下标。
         *
         * @param operations 操作流水，每个元素为 {type, value}
         * @return 每次查询的答案列表，未达到返回 -1
         */
        public List<Integer> accountFlowQuery2(int[][] operations) {
            List<Integer> ans = new ArrayList<>();

            // 余额数组
            List<Long> balances = new ArrayList<>();
            // 余额对应的存款操作下标 从 1 开始计数
            List<Integer> depositOpIndices = new ArrayList<>();

            long balance = 0;
            for (int i = 0; i < operations.length; i++) {
                int type = operations[i][0];
                int value = operations[i][1];

                if (type == DEPOSIT) {
                    balance += value;
                    balances.add(balance);
                    depositOpIndices.add(i + 1);
                } else if (type == QUERY) {
                    // Arrays.binarySearch(); JDK8实现的二分查找
                    int pos = binarySearch(balances, value);
                    ans.add(pos >= balances.size() ? -1 : depositOpIndices.get(pos));
                }
            }

            return ans;
        }

        int binarySearch(List<Long> balances, long target) {
            int l = -1, r = balances.size();

            while (l + 1 != r) {
                int mid = (l + r) / 2;
                if (balances.get(mid) < target) {
                    l = mid;
                } else {
                    r = mid;
                }
            }
            return r;
        }
    }
}
