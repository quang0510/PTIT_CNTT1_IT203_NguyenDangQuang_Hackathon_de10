package HN_K24_CNTT1_NguyenDangQuang_10.Cau2;

import java.util.Scanner;

public class Phan2 {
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

        System.out.print("mời bạn nhập giá trị cần chèn vào mảng : ");
        int x = sc.nextInt();

        System.out.print("mời bạn nhập vị trí index cần chèn (0 <= index <= n) : ");
        int index = sc.nextInt();

        if (index < 0 || index > n) {
            System.out.println("vị trí không hợp lệ");
            return;
        }

        int[] newArr = new int[n + 1];

        for (int i = 0; i < index; i++) {
            newArr[i] = arr[i];
        }
        newArr[index] = x;

        for (int i = index; i < n; i++) {
            newArr[i + 1] = arr[i];
        }

        System.out.println("Mảng sau khi chèn là : ");

        for (int i = 0; i < newArr.length; i++) {
            System.out.printf("%d \t", newArr[i]);
        }
    }
}