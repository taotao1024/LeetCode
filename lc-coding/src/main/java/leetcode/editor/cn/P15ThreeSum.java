package leetcode.editor.cn;

// 三数之和
//给你一个整数数组 nums ，判断是否存在三元组 [nums[i], nums[j], nums[k]] 满足 i != j、i != k 且 j != 
//k ，同时还满足 nums[i] + nums[j] + nums[k] == 0 。请你返回所有和为 0 且不重复的三元组。 
//
// 注意：答案中不可以包含重复的三元组。 
//
// 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [-1,0,1,2,-1,-4]
//输出：[[-1,-1,2],[-1,0,1]]
//解释：
//nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0 。
//nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0 。
//nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0 。
//不同的三元组是 [-1,0,1] 和 [-1,-1,2] 。
//注意，输出的顺序和三元组的顺序并不重要。
// 
//
// 示例 2： 
//
// 
//输入：nums = [0,1,1]
//输出：[]
//解释：唯一可能的三元组和不为 0 。
// 
//
// 示例 3： 
//
// 
//输入：nums = [0,0,0]
//输出：[[0,0,0]]
//解释：唯一可能的三元组和为 0 。
// 
//
// 
//
// 提示： 
//
// 
// 3 <= nums.length <= 3000 
// -10⁵ <= nums[i] <= 10⁵ 
// 
//
// Related Topics 数组 双指针 排序 👍 8300 👎 0


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class P15ThreeSum {

    public static void main(String[] args) {
        Solution solution = new P15ThreeSum().new Solution();

        check(solution, new int[]{-1, 0, 1, 2, -1, -4}, Arrays.asList(
                Arrays.asList(-1, -1, 2),
                Arrays.asList(-1, 0, 1)
        ));
        check(solution, new int[]{0, 1, 1}, Arrays.asList());
        check(solution, new int[]{0, 0, 0}, Arrays.asList(
                Arrays.asList(0, 0, 0)
        ));
        check(solution, new int[]{-2, 0, 1, 1, 2}, Arrays.asList(
                Arrays.asList(-2, 0, 2),
                Arrays.asList(-2, 1, 1)
        ));
        check(solution, new int[]{3, 0, -2, -1, 1, 2}, Arrays.asList(
                Arrays.asList(-2, -1, 3),
                Arrays.asList(-2, 0, 2),
                Arrays.asList(-1, 0, 1)
        ));
        check(solution, new int[]{0, 0, 0, 0}, Arrays.asList(
                Arrays.asList(0, 0, 0)
        ));

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, int[] nums, List<List<Integer>> expected) {
        List<List<Integer>> actual = solution.threeSum2(nums);
        List<List<Integer>> normalizedActual = normalize(actual);
        List<List<Integer>> normalizedExpected = normalize(expected);

        if (!normalizedActual.equals(normalizedExpected)) {
            throw new AssertionError("nums=" + Arrays.toString(nums)
                    + ", expected=" + normalizedExpected
                    + ", actual=" + normalizedActual);
        }
    }

    private static List<List<Integer>> normalize(List<List<Integer>> data) {
        List<List<Integer>> result = new ArrayList<>();

        for (List<Integer> item : data) {
            List<Integer> copy = new ArrayList<>(item);
            copy.sort(Integer::compareTo);
            result.add(copy);
        }

        result.sort((a, b) -> {
            if (a.size() != b.size()) {
                return Integer.compare(a.size(), b.size());
            }
            for (int i = 0; i < a.size(); i++) {
                int cmp = a.get(i).compareTo(b.get(i));
                if (cmp != 0) {
                    return cmp;
                }
            }
            return 0;
        });

        return result;
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        /**
         * 时间复杂度 O(n^3)
         * 辅助空间复杂度：O(k)，最坏 O(n^2)
         *
         * @param nums
         * @return
         */
        public List<List<Integer>> threeSum(int[] nums) {
            HashSet<List<Integer>> set = new HashSet<>();
            for (int i = 0; i < nums.length; i++) {
                for (int j = i + 1; j < nums.length; j++) {
                    for (int k = j + 1; k < nums.length; k++) {
                        if (nums[i] + nums[j] + nums[k] == 0) {
                            List<Integer> item = new ArrayList<Integer>();
                            item.add(nums[i]);
                            item.add(nums[j]);
                            item.add(nums[k]);
                            item.sort(null);
                            set.add(item);
                        }
                    }
                }
            }
            return new ArrayList<>(set);
        }

        /**
         * 时间复杂度 O(n^2 + nlogn)
         * 空间复杂度：O(k)，最坏 O(n^2)
         *
         * @param nums
         * @return
         */
        public List<List<Integer>> threeSum1(int[] nums) {
            Arrays.sort(nums); // 先排序
            List<List<Integer>> res = new ArrayList<>();

            for (int i = 0; i < nums.length; i++) {
                // 跳过重复元素
                if (i > 0 && nums[i] == nums[i - 1]) continue;

                // 双指针，目标是找到 nums[l] + nums[r] = -nums[i]
                int l = i + 1, r = nums.length - 1;
                int target = -nums[i];

                while (l < r) {
                    int sum = nums[l] + nums[r];
                    if (sum == target) {
                        res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                        l++;
                        r--;
                        // 跳过重复元素
                        while (l < r && nums[l] == nums[l - 1]) l++;
                        while (l < r && nums[r] == nums[r + 1]) r--;
                    } else if (sum < target) {
                        l++;
                    } else {
                        r--;
                    }
                }
            }

            return res;
        }

        /**
         * 时间复杂度 O(n^2 + nlogn)
         * 空间复杂度：O(k)，最坏 O(n^2)
         *
         * @param nums
         * @return
         */
        public List<List<Integer>> threeSum2(int[] nums) {
            Arrays.sort(nums);
            Set<List<Integer>> set = new HashSet<List<Integer>>();

            for (int i = 0; i < nums.length; i++) { // 时间复杂度 O(n)
                // 避免重复计算
                if (i > 0 && nums[i] == nums[i - 1]) {
                    continue;
                }

                int target = -nums[i];
                int l = i + 1;
                int r = nums.length - 1;

                while (l < r) { // 时间复杂度 O(n)
                    // sum = 9   target =10 l++
                    // sum = 11  target =10 r--
                    int sum = nums[r] + nums[l];

                    if (target > sum) {
                        l++;
                    } else if (target < sum) {
                        r--;
                    } else { // target == sum
                        set.add(Arrays.asList(nums[i], nums[r], nums[l]));
                        r--;
                        l++;
                    }
                }
            }

            return new ArrayList<>(set);
        }
    }
//leetcode submit region end(Prohibit modification and deletion)

}