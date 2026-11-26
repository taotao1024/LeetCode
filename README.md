# LeetCode
面向LeetCode编程

## 初始化
 - 请安装插件 ```leetcode-editor/shuzijun``` 地址 [leetcode-editor](https://github.com/shuzijun/leetcode-editor)
 - 配置```TempFilePath```
 - 勾选```Custom Template```
 - 修改```CodeFileName``` 为
 ```
P${question.frontendQuestionId}$!velocityTool.camelCaseName(${question.titleSlug})
 ```
 - 修改```CodeTemplate``` 为 
 ```
package leetcode.editor.cn;

// ${question.title}
${question.content}

public class P${question.frontendQuestionId}$!velocityTool.camelCaseName(${question.titleSlug}) {

    public static void main(String[] args) {
        Solution solution = new P${question.frontendQuestionId}$!velocityTool.camelCaseName(${question.titleSlug})().new Solution();
    }

    ${question.code}
}
   ```

 - 如下图所示
![插件配置.png](doc/images/%E6%8F%92%E4%BB%B6%E9%85%8D%E7%BD%AE.png)

## 使用说明

插件右键菜单各项含义
- **open question**：拉取题目，生成本地代码文件（下载题目，就是它）
- **open content**：在 IDE 内打开题目描述面板
- **open solution**：查看题解
- **open in web**：浏览器打开题目网页
- **Run Code**：本地运行调试
- **Submit**：提交到力扣
- **Testcase**：自定义测试用例
