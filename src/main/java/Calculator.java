import java.util.Scanner;

/**
 * 简单的命令行计算器
 * 支持加减乘除四则运算
 */
public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculation = true;

        System.out.println("=== 简单计算器 ===");

        while (continueCalculation) {
            try {
                // 获取第一个数字
                double num1 = getNumberInput(scanner, "请输入第一个数字: ");

                // 获取运算符
                String operator = getOperatorInput(scanner);

                // 获取第二个数字
                double num2 = getNumberInput(scanner, "请输入第二个数字: ");

                // 执行计算并显示结果
                double result = calculate(num1, operator, num2);
                System.out.println("结果: " + num1 + " " + operator + " " + num2 + " = " + result);

            } catch (ArithmeticException e) {
                System.out.println("错误：" + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("错误：" + e.getMessage());
            }

            // 询问是否继续
            continueCalculation = askToContinue(scanner);
            System.out.println();
        }

        System.out.println("感谢使用！");
        scanner.close();
    }

    /**
     * 获取数字输入
     */
    private static double getNumberInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("错误：请输入有效的数字！");
            }
        }
    }

    /**
     * 获取运算符输入
     */
    private static String getOperatorInput(Scanner scanner) {
        while (true) {
            System.out.print("请输入运算符 (+, -, *, /): ");
            String operator = scanner.nextLine().trim();

            if (operator.equals("+") || operator.equals("-")
                    || operator.equals("*") || operator.equals("/")) {
                return operator;
            } else {
                System.out.println("错误：请输入有效的运算符 (+, -, *, /)！");
            }
        }
    }

    /**
     * 执行计算
     */
    private static double calculate(double num1, String operator, double num2) {
        switch (operator) {
            case "+":
                return add(num1, num2);
            case "-":
                return subtract(num1, num2);
            case "*":
                return multiply(num1, num2);
            case "/":
                return divide(num1, num2);
            default:
                throw new IllegalArgumentException("无效的运算符: " + operator);
        }
    }

    /**
     * 加法
     */
    private static double add(double a, double b) {
        return a + b;
    }

    /**
     * 减法
     */
    private static double subtract(double a, double b) {
        return a - b;
    }

    /**
     * 乘法
     */
    private static double multiply(double a, double b) {
        return a * b;
    }

    /**
     * 除法
     */
    private static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("除数不能为零！");
        }
        return a / b;
    }

    /**
     * 询问用户是否继续
     */
    private static boolean askToContinue(Scanner scanner) {
        while (true) {
            System.out.print("是否继续? (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y")) {
                return true;
            } else if (input.equals("n")) {
                return false;
            } else {
                System.out.println("错误：请输入 y 或 n！");
            }
        }
    }
}
