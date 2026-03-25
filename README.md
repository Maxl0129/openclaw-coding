# Java 简单计算器

一个使用 Java 开发的命令行计算器，支持加减乘除四则运算。

## 功能特性

- 加法 (+)
- 减法 (-)
- 乘法 (*)
- 除法 (/)
- 友好的错误处理（除零检查、非法输入处理）
- 循环计算，支持多次连续运算

## 环境要求

- JDK 8 或更高版本

## 项目结构

```
openclaw-coding/
├── src/
│   └── main/
│       └── java/
│           └── Calculator.java
├── README.md
└── TASK.md
```

## 编译和运行

### 1. 编译

```bash
javac src/main/java/Calculator.java
```

### 2. 运行

```bash
java -cp src/main/java Calculator
```

或者在编译后进入源码目录运行：

```bash
cd src/main/java
java Calculator
```

## 使用示例

```
=== 简单计算器 ===
请输入第一个数字: 10
请输入运算符 (+, -, *, /): +
请输入第二个数字: 5
结果: 10.0 + 5.0 = 15.0
是否继续? (y/n): y

请输入第一个数字: 20
请输入运算符 (+, -, *, /): /
请输入第二个数字: 0
错误：除数不能为零！
是否继续? (y/n): n

感谢使用！
```

## 开发者

本项目是 OpenClaw 编码练习的一部分。
