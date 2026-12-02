package com.od.editor.od2026;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * 商品计税金额计算。
 * <p>
 * https://zhuanlan.zhihu.com/p/2109956897793233997
 * <p>问题：发票系统中商品最终金额 = 商品单价 * 数量 + 税费。
 * 价内税已包含在商品价格中，无需重复计算；只有满足 withinPriceFlag = N 且 accountingFlag = Y
 * 的税种属于价外税，需要单独计算。税种列表中同名税种只保留最后一个。</p>
 *
 * <p>价外税总额不能超过商品总价的一半，即 floor(unitPrice * quantity / 2)。
 * 每项价外税只能整体计入或不计入，目标是在不超过上限的前提下使计入的价外税总额最大。</p>
 *
 * <p>算法：先按税种名称去重并保留最后一个，再筛出价外税。之后把问题转化为 0/1 背包：
 * dp[j] 表示是否可以选择若干价外税，使其税额总和恰好为 j。
 * 初始 dp[0] = true，倒序遍历容量更新状态，最后从上限往下找到第一个可达金额。</p>
 *
 * <p>复杂度：设价外税种类数为 m，上限为 cap。时间复杂度 O(m * cap)，空间复杂度 O(cap)。
 * 商品总价与最终金额使用 long 计算。</p>
 */
public class AC_1_商品计税金额计算 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, 100, 1, new Tax[]{
                new Tax("a", 'N', 'Y', 30),
                new Tax("b", 'N', 'Y', 25),
                new Tax("c", 'N', 'Y', 20),
                new Tax("d", 'Y', 'Y', 1000)
        }, 150L);

        check(solution, 100, 2, new Tax[]{
                new Tax("A", 'N', 'Y', 30),
                new Tax("B", 'Y', 'Y', 50),
                new Tax("A", 'N', 'Y', 40)
        }, 240L);

        check(solution, 100, 1, new Tax[]{
                new Tax("a", 'N', 'Y', 60)
        }, 100L);

        check(solution, 10, 3, new Tax[]{
                new Tax("a", 'N', 'N', 5),
                new Tax("b", 'Y', 'Y', 4),
                new Tax("c", 'Y', 'N', 6)
        }, 30L);

        check(solution, 100, 1, new Tax[]{
                new Tax("A", 'N', 'Y', 10),
                new Tax("A", 'N', 'Y', 40),
                new Tax("B", 'N', 'Y', 20)
        }, 140L);

        check(solution, 50, 2, new Tax[]{
                new Tax("A", 'N', 'Y', 20),
                new Tax("B", 'N', 'Y', 30)
        }, 150L);

        check(solution, 100, 2, new Tax[]{
                new Tax("A", 'N', 'Y', 70),
                new Tax("B", 'N', 'N', 80),
                new Tax("C", 'Y', 'Y', 90),
                new Tax("D", 'N', 'Y', 40)
        }, 270L);

        check(solution, 100, 2, new Tax[0], 200L);
    }

    private static void check(Solution solution, int unitPrice, int quantity, Tax[] taxes, long expected) {
        long actual = solution.calculateFinalAmount2(unitPrice, quantity, taxes);
        if (actual != expected) {
            throw new AssertionError("unitPrice=" + unitPrice
                    + ", quantity=" + quantity
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    public static class Tax {
        private final String taxName;
        private final char withinPriceFlag;
        private final char accountingFlag;
        private final long taxAmount;

        public Tax(String taxName, char withinPriceFlag, char accountingFlag, long taxAmount) {
            this.taxName = taxName;
            this.withinPriceFlag = withinPriceFlag;
            this.accountingFlag = accountingFlag;
            this.taxAmount = taxAmount;
        }
    }

    static class Solution {
        /**
         * 计算商品计税后的最终金额。
         *
         * @param unitPrice 商品单价
         * @param quantity  商品数量
         * @param taxes     税种列表
         * @return 最终金额 = 商品总价 + 最优价外税金额
         */
        public long calculateFinalAmount(int unitPrice, int quantity, Tax[] taxes) {
            long goodsAmount = (long) unitPrice * quantity;

            if (taxes == null || taxes.length == 0) {
                return goodsAmount;
            }

            // 同名税种只保留最后一个
            Map<String, Tax> lastTaxMap = new HashMap<>();
            for (Tax tax : taxes) {
                lastTaxMap.put(tax.taxName, tax);
            }

            int cap = (int) (goodsAmount / 2);
            boolean[] dp = new boolean[cap + 1];
            dp[0] = true;

            for (Tax tax : lastTaxMap.values()) {
                // 只有 (N, Y) 组合属于需要单独计算的价外税
                if (tax.withinPriceFlag != 'N' || tax.accountingFlag != 'Y') {
                    continue;
                }

                if (tax.taxAmount <= 0 || tax.taxAmount > cap) {
                    continue;
                }

                int amount = (int) tax.taxAmount;

                // 0/1 背包：每项税只能选或不选一次，容量倒序避免重复选择
                for (int j = cap; j >= amount; j--) {
                    if (dp[j - amount]) {
                        dp[j] = true;
                    }
                }
            }

            int bestTaxAmount = 0;
            for (int j = cap; j >= 0; j--) {
                if (dp[j]) {
                    bestTaxAmount = j;
                    break;
                }
            }

            return goodsAmount + bestTaxAmount;
        }

        public long calculateFinalAmount2(int unitPrice, int quantity, Tax[] taxes) {
            long goodsAmount = (long) unitPrice * quantity;

            if (taxes == null || taxes.length == 0) {
                return goodsAmount;
            }

            // 同名税种只保留最后一个
            Map<String, Tax> lastTaxMap = new HashMap<>();
            for (Tax tax : taxes) {
                lastTaxMap.put(tax.taxName, tax);
            }

            long cap = goodsAmount / 2;

            // reachable 表示当前能凑出的所有税额
            TreeSet<Long> reachable = new TreeSet<>();
            reachable.add(0L);

            for (Tax tax : lastTaxMap.values()) {
                // 只有 (N, Y) 是价外税
                if (tax.withinPriceFlag != 'N' || tax.accountingFlag != 'Y') {
                    continue;
                }

                long amount = tax.taxAmount;
                if (amount <= 0 || amount > cap) {
                    continue;
                }

                // 注意：不能直接遍历 reachable 并同时 add，否则会重复使用当前税种
                List<Long> added = new ArrayList<>();

                for (long sum : reachable) {
                    long next = sum + amount;
                    if (next <= cap) {
                        added.add(next);
                    }
                }

                reachable.addAll(added);
            }

            // TreeSet 最后一个元素就是不超过上限的最大税额
            return goodsAmount + reachable.last();
        }

    }
}
