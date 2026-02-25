package HN_K24_CNTT1_NguyenDangQuang_10.Cau3;

import java.util.Scanner;

public class Phan1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // nhập mảng A
        System.out.print("nhập số lượng phần tử của mảng A : ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("số lượng phần tử không hợp lệ");
            return;
        }

        int[] arrA = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("mời bạn nhập phần tử thứ %d của A : ", i + 1);
            arrA[i] = sc.nextInt();
        }

        // nhập mảng B
        System.out.print("nhập số lượng phần tử của mảng B : ");
        int m = sc.nextInt();

        if (m <= 0) {
            System.out.println("số lượng phần tử không hợp lệ");
            return;
        }

        int[] arrB = new int[m];

        for (int i = 0; i < m; i++) {
            System.out.printf("mời bạn nhập phần tử thứ %d của B : ", i + 1);
            arrB[i] = sc.nextInt();
        }

        System.out.println("Các phần tử thỏa mãn là :");

        for (int i = 0; i < n; i++) {

            int count = 0;

            // đếm số lần xuất hiện trong A
            for (int j = 0; j < n; j++) {
                if (arrA[i] == arrA[j]) {
                    count++;
                }
            }

            if (count == 1) {

                boolean found = false;

                // kiểm tra có trong B không
                for (int k = 0; k < m; k++) {
                    if (arrA[i] == arrB[k]) {
                        found = true;
                        break;
                    }
                }

                // nếu không có trong B thì in ra
                if (!found) {
                    System.out.printf("%d \t", arrA[i]);
                }
            }
        }
    }
}