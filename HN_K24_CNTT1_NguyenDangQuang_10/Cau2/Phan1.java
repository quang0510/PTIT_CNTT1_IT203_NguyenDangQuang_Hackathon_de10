package HN_K24_CNTT1_NguyenDangQuang_10.Cau2;

import java.util.Scanner;

public class Phan1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("nhập số lượng phần tử của mảng : ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("số lượng phần tử không hợp lệ");
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("mời bạn nhập phần tử thứ %d : ", i + 1);
            arr[i] = sc.nextInt();
        }

        int currentLength = 1;
        int maxLength = 1;

        for (int i = 1; i < n; i++) {

            if (arr[i] > arr[i - 1]) {
                currentLength++;
            } else {
                currentLength = 1;
            }

            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        System.out.printf("độ dài dãy tăng liên tiếp dài nhất là : %d\n", maxLength);
    }
}