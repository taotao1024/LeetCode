package com.od.editor.od2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * XYZ_1:2:3。
 *
 * <p>问题：用数字 1 到 9 各一次，组成 3 个三位数。
 * 这 3 个三位数需要满足比例为 1:2:3，即第二个数等于第一个数的 2 倍，
 * 第三个数等于第一个数的 3 倍。请找出所有满足条件的组合。</p>
 *
 * <p>算法：枚举第一个数 x。因为第三个数为 3x 且必须是三位数，所以 x 最大不超过 329；
 * 因为 x 本身是三位数且不能使用 0，所以从 123 开始枚举即可。
 * 对每个 x，计算 y = 2x、z = 3x，然后检查 x、y、z 的 9 个数字是否恰好为 1 到 9 且互不重复。</p>
 *
 * <p>复杂度：枚举范围最多 207 个数，每次校验固定 9 位数字，因此时间复杂度 O(1)；
 * 结果数组最多 4 组，额外空间 O(1)，不计返回结果。</p>
 */
public class AC_1_XYZ_1_2_3 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, Arrays.asList(
                Arrays.asList(192, 384, 576),
                Arrays.asList(219, 438, 657),
                Arrays.asList(273, 546, 819),
                Arrays.asList(327, 654, 981)
        ));

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, List<List<Integer>> expected) {
        List<int[]> actual = solution.findRatio123();
//        List<int[]> actual = solution.findRatio123ByPermutation();

        if (actual.size() != expected.size()) {
            throw new AssertionError("expected=" + expected
                    + ", actual=" + actual);
        }

        for (int i = 0; i < actual.size(); i++) {
            int[] arr = actual.get(i);
            List<Integer> exp = expected.get(i);

            if (arr.length != 3
                    || arr[0] != exp.get(0)
                    || arr[1] != exp.get(1)
                    || arr[2] != exp.get(2)) {
                throw new AssertionError("expected=" + exp
                        + ", actual=" + Arrays.toString(arr));
            }
        }
    }

    static class Solution {

        /**
         * 找出所有由 1 到 9 各用一次组成、且比例为 1:2:3 的三位数组合。
         * <p>
         * 穷举法
         * <p>
         * 时间复杂度 O(1)
         * 空间复杂度 O(1)
         *
         * @return
         */
        public List<int[]> findRatio123() {
            List<int[]> ans = new ArrayList<>(); // 返回结果不计入空间复杂的计算 O(1)

            /**
             * 数字1~9的和是1+2+3+...+9=45;
             * 因为x+y+z=x+2x+3x=6x
             * 所以可以推出第一个数 一定是3的整数倍
             * 可以讲for()中的i++换成i+=3
             */
            for (int i = 123; i <= 333; i += 3) { // 固定数量 时间复杂度 O(1)
                int x = i;
                int y = i * 2;
                int z = i * 3;
                if (checkNum(x, y, z)) {
                    ans.add(new int[]{x, y, z});
                }
            }

            return ans;
        }

        /**
         * 验证三位数是否满足条件
         *
         * <p>数字 0 不允许出现；同一个数字重复出现则返回 false。
         * 三个三位数一共正好 9 位，只要每一位都在 1 到 9 且不重复，
         * 就必然恰好用完了 1 到 9。</p>
         *
         * @param x 第1位数
         * @param y 第2位数
         * @param z 第3位数
         * @return
         */
        private boolean checkNum(int x, int y, int z) {
            boolean[] bs = new boolean[10]; // 固定长度空间复杂度 O(1)
            Arrays.fill(bs, false);
            int[] xyz = new int[]{x, y, z};

            for (int i : xyz) { // 固定大小3时间复杂度 O(1)
                while (i > 0) { // while循环之和固定为3 时间复杂度 O(1)
                    // i 位数不为 0 且 i 位数在 bs 中
                    if (i % 10 != 0 && !bs[i % 10]) {
                        // i 位数-1
                        bs[i % 10] = true;
                        i = i / 10;
                    } else {
                        return false;
                    }
                }
            }

            return true;
        }


        public List<int[]> findRatio123ByPermutation() {
            List<int[]> ans = new ArrayList<>();

            int[] path = new int[9];
            boolean[] used = new boolean[10];

            backtrack(0, path, used, ans);

            // 按第一个数从小到大排序
            ans.sort((a, b) -> Integer.compare(a[0], b[0]));

            return ans;
        }

        /**
         * 回溯生成 1~9 的全排列。
         *
         * @param index 当前正在填充 path 的第几个位置
         * @param path  当前排列，长度为 9
         * @param used  数字是否已经被使用
         * @param ans   结果集合
         */
        private void backtrack(int index, int[] path, boolean[] used, List<int[]> ans) {
            if (index == 9) {
                int x = buildNumber(path, 0);
                int y = buildNumber(path, 3);
                int z = buildNumber(path, 6);

                if (y == x * 2 && z == x * 3) {
                    ans.add(new int[]{x, y, z});
                }

                return;
            }

            for (int digit = 1; digit <= 9; digit++) {
                if (used[digit]) {
                    continue;
                }

                used[digit] = true;
                path[index] = digit;

                backtrack(index + 1, path, used, ans);

                // 回溯：恢复状态
                used[digit] = false;
            }
        }

        /**
         * 从 path 的 start 位置开始，取 3 个数字组成三位数。
         */
        private int buildNumber(int[] path, int start) {
            return path[start] * 100
                    + path[start + 1] * 10
                    + path[start + 2];
        }

    }
}
