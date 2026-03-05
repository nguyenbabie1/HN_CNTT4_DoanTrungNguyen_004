package Bai1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class StudentManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> students = new ArrayList<>();
        System.out.print("Nhập số lượng sinh viên: ");
        int n = sc.nextInt();
        sc.nextLine();
        if(n <= 0) {
            System.out.println("Lỗi:Số lượng sinh viên không hợp lệ.");
            return;
        }
        System.out.println("Nhập tên sinh viên:");
        for (int i = 0;i < n;i++) {
            System.out.print("Sinh viên" + (i + 1)+": ");
            students.add(sc.nextLine().trim());
        }
        // tìm tên dài nhất
        String longestName = students.get(0);
        for (String name : students) {
            if (name.length() > longestName.length()) {
                longestName = name;
            }
        }
        // sắp xếp alphabet
        Collections.sort(students);
        // đếm tên bắt đầu bằng A
        int countA = 0;
        for (String name : students) {
            if (name.toLowerCase().startsWith("a")) {
                countA++;
            }
        }
        System.out.println("Longest name: " + longestName);
        System.out.printf("Sorted List: ");
        for (int i = 0;i < students.size();i++) {
            System.out.print(students.get(i));
            if (i < students.size() - 1) {
                System.out.printf(" ");
            }
        }
        System.out.println();
        System.out.println("Number of names starting with A: " + countA);
        sc.close();
    }
}