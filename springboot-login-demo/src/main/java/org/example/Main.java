package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  // 创建 Scanner 对象
        System.out.println("请输入内容：");

        String input = scanner.nextLine();          // 读取用户输入
        System.out.println("你输入了：" + input);

        scanner.close();                            // 关闭 Scanner
    }
}

