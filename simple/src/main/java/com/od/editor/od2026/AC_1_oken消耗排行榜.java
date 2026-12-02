package com.od.editor.od2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Token 消耗排行榜。
 * <p>
 * https://zhuanlan.zhihu.com/p/2108272992107108075
 * <p>问题：根据员工每次使用 AI 编程助手消耗的 token 记录，统计每位员工总消耗量，
 * 返回总消耗量最高的 k 名员工工号。排序规则：总消耗量降序；相同则工号升序；
 * k 大于员工总数时返回全部员工。</p>
 *
 * <p>算法：哈希表聚合 + 排序。先用 HashMap 将同一员工的多条记录累加为总消耗量，
 * 再把 entrySet 转成 List，按总消耗量降序、工号升序排序，最后取前 min(k, 员工总数) 个工号。
 * 使用 long 保存总消耗量，避免多条记录累加后超过 int 范围。</p>
 *
 * <p>复杂度：设记录数 n，不同员工数 m。时间复杂度 O(n + m log m)，空间复杂度 O(m)。</p>
 */
public class AC_1_oken消耗排行榜 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, new int[][]{{1, 100}, {2, 200}, {1, 50}, {3, 200}}, 2, new int[]{2, 3});
        check(solution, new int[][]{{1, 100}, {2, 200}, {1, 50}, {3, 200}}, 3, new int[]{2, 3, 1});
        check(solution, new int[][]{{5, 100}, {1, 100}, {3, 50}}, 2, new int[]{1, 5});
        check(solution, new int[][]{{5, 100}, {1, 100}, {3, 50}}, 10, new int[]{1, 5, 3});

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[][] records, int k, int[] expected) {
        List<Integer> actual = solution.topKTokenEmployees(records, k);
        int[] actualArray = new int[actual.size()];
        for (int i = 0; i < actual.size(); i++) {
            actualArray[i] = actual.get(i);
        }

        if (!Arrays.equals(actualArray, expected)) {
            throw new AssertionError("records=" + Arrays.deepToString(records)
                    + ", k=" + k
                    + ", expected=" + Arrays.toString(expected)
                    + ", actual=" + Arrays.toString(actualArray));
        }
    }

    static class Solution {
        /**
         * 返回 token 总消耗量最高的 k 名员工工号。
         *
         * @param records 消耗记录，每条记录为 {empId, tokens}
         * @param k       需要返回的员工人数
         * @return 按总消耗量降序、工号升序排列的员工工号列表
         */
        public List<Integer> topKTokenEmployees(int[][] records, int k) {
            // 统计分数
            Map<Integer, Long> totalMap = new HashMap<>();
            for (int[] record : records) {
                int empId = record[0];
                long tokens = record[1];
                totalMap.put(empId, totalMap.getOrDefault(empId, 0L) + tokens);
            }
            // map转list并排序
            List<Map.Entry<Integer, Long>> entries = new ArrayList<>(totalMap.entrySet());
            entries.sort((e1, e2) -> {
                // 先比较val
                int cmp = Long.compare(e2.getValue(), e1.getValue());
                if (cmp != 0) {
                    return cmp;
                }
                // val相同时比较key
                return Integer.compare(e1.getKey(), e2.getKey());
            });
            // 封装结果
            List<Integer> ans = new ArrayList<>();
            int limit = Math.min(k, entries.size());
            for (int i = 0; i < limit; i++) {
                ans.add(entries.get(i).getKey());
            }

            return ans;
        }

        public List<Integer> topKTokenEmployees1(int[][] records, int k) {
            // key: 员工id, value: 总消耗量
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int[] item : records) {
                if (map.containsKey(item[0])) {
                    map.put(item[0], map.get(item[0]) + item[1]);
                } else {
                    map.put(item[0], item[1]);
                }
            }

            // key: 总消耗量, value: 员工id列表
            HashMap<Integer, List<Integer>> map_2 = new HashMap<>();
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (map_2.containsKey(entry.getValue())) {
                    map_2.get(entry.getValue()).add(entry.getKey());
                } else {
                    ArrayList<Integer> item = new ArrayList<>();
                    item.add(entry.getKey());
                    map_2.put(entry.getValue(), item);
                }
            }
            // 消耗排序
            List<Integer> collect = map_2.keySet().stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
            // 封装结果
            ArrayList<Integer> rst = new ArrayList<>();
            for (Integer i : collect) {
                if (rst.size() >= k) {
                    return rst;
                }

                if (k - (rst.size() + map_2.get(i).size()) >= 0) {
                    // 有剩余
                    rst.addAll(map_2.get(i));
                } else {
                    // 人数超限 需要裁剪
                    List<Integer> list = map_2.get(i);
                    list.sort(null);
                    for (int j = 0; j < k - rst.size(); j++) {
                        rst.add(list.get(j));
                    }
                }
            }

            return rst;
        }
    }
}
