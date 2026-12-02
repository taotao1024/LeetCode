package com.od.editor.od2026;

/**
 * 智能文本压缩解码。
 * <p>
 * https://zhuanlan.zhihu.com/p/2109957620861871973
 * <p>问题：给定按特殊规则压缩后的字符串，将其还原为原始字符串。
 * 压缩规则：连续重复字符表示为“字符 + 重复次数”；
 * 原始字符串中的数字字符用方括号包裹，例如 [1]3 表示字符 '1' 重复 3 次；
 * 非数字字符直接与重复次数拼接，例如 a3 表示字符 'a' 重复 3 次。</p>
 *
 * <p>算法：从左到右扫描压缩串。遇到 '[' 时，读取方括号内的数字字符作为待重复字符，
 * 跳过 ']' 后继续读取后续连续数字作为重复次数；遇到普通字符时，直接作为待重复字符，
 * 再读取其后的连续数字作为重复次数。最后把该字符追加到结果中对应次数。</p>
 *
 * <p>复杂度：设压缩串长度为 n，解码后长度为 m。时间复杂度 O(n + m)，空间复杂度 O(m)。</p>
 */
public class AC_1_智能文本压缩解码 {

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, "a3b2c1", "aaabbc");
        check(solution, "[1]3[2]3", "111222");
        check(solution, "a1[1]2b1!2", "a11b!!");
        check(solution, "a12b3", "aaaaaaaaaaaabbb");
        check(solution, "[0]1", "0");
        check(solution, "a1b1c1", "abc");
        check(solution, "#2@1", "##@");
        check(solution, "x1[0]2y1[9]2", "x00y99");

        System.out.println("所有测试通过");
    }

    private static void check(Solution solution, String compressed, String expected) {
        String actual = solution.decompress2(compressed);
        if (!expected.equals(actual)) {
            throw new AssertionError("compressed=" + compressed
                    + ", expected=" + expected
                    + ", actual=" + actual);
        }
    }

    static class Solution {
        /**
         * 将压缩字符串还原为原始字符串。
         *
         * @param compressed 压缩后的字符串
         * @return 还原后的原始字符串
         */
        public String decompress(String compressed) {
            if (compressed == null || compressed.length() == 0) {
                return "";
            }

            StringBuilder res = new StringBuilder();
            int i = 0;
            int n = compressed.length();

            while (i < n) {
                char ch;

                // 方括号包裹的是原始数字字符，例如 [1]3
                if (compressed.charAt(i) == '[') {
                    ch = compressed.charAt(i + 1);
                    i = compressed.indexOf(']', i + 2) + 1;
                } else {
                    // 普通字符直接与重复次数拼接，例如 a3
                    ch = compressed.charAt(i);
                    i++;
                }

                // 读取重复次数，支持多位数字，例如 a12
                int count = 0;
                while (i < n && Character.isDigit(compressed.charAt(i))) {
                    count = count * 10 + (compressed.charAt(i) - '0');
                    i++;
                }

                // 将当前字符追加指定次数
                for (int k = 0; k < count; k++) {
                    res.append(ch);
                }
            }

            return res.toString();
        }

        public String decompress2(String compressed) {
            char[] charArray = compressed.toCharArray();

            StringBuilder stringBuilder = new StringBuilder();
            int i = 0;
            while (i < compressed.length()) {
                char item;
                if (charArray[i] == '[' && charArray[i + 2] == ']') {
                    item = charArray[i + 1];
                    i = i + 3;
                } else {
                    item = charArray[i];
                    i++;
                }

                int count = 0;
                while (i < charArray.length && Character.isDigit(charArray[i])) {
                    count = count * 10 + charArray[i] - '0';
                    i++;
                }

                for (int k = 0; k < count; k++) {
                    stringBuilder.append(item);
                }
            }
            return stringBuilder.toString();
        }
    }
}
