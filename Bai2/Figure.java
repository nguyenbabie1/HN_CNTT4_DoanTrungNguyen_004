package Bai2;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;

public class Figure {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử:");
        int count = sc.nextInt();
        if(count <= 0) {
            System.out.println("Lỗi:Số lượng sinh viên không hợp lệ.");
            return;
        }
        LinkedList<Integer> number = new LinkedList<>();
        for(int i=1; i<=count;i++){
            System.out.printf("Input:",i);
            int input = sc.nextInt();
            number.add(input);
        }
        for(int i : number){
            System.out.printf("%d\t",i);
        }
        System.out.println();
        //sử dụng map để lưu số nguyên
        Map<Integer,Integer> arr = new HashMap<>();
        //đếm số lần xuất hiện
        for (int i : number){
            arr.put(i,arr.getOrDefault(i,0)+1);
        }
        //int kết quả
        arr.forEach((key,value)->{
            System.out.println(key+"xuất hiện:"+value+"lần");
        });
    }
}
