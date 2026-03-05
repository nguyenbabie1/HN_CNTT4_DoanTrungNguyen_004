package Bai3;

import java.util.Scanner;
import java.util.Stack;

public class Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        System.out.print("Nhập số nguyên không âm: ");
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println("Output: 0");
            return;
        }
        //chuyển đổi sang nhị phân
        while (n > 0) {
            int remainder = n % 2;
            stack.push(remainder);
            n = n / 2;
        }
        //in kết quả
        System.out.print("Output: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
    }
}