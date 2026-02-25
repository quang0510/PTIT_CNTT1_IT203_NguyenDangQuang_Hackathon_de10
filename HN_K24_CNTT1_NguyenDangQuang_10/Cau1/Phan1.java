package HN_K24_CNTT1_NguyenDangQuang_10.Cau1;

import java.util.Scanner;

public class Phan1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("nhập chuỗi : ");
        String str = sc.nextLine();

        if (str.isEmpty()) {
            System.out.println("không được để trống ");
            return;
        }

        int count = 0;
        int i = 0;

        while (i < str.length()) {

            // bỏ qua khoảng trắng
            while (i < str.length() && str.charAt(i) == ' ') {
                i++;
            }
            if (i >= str.length()) break;

            boolean isValid = true;

            while (i < str.length() && str.charAt(i) != ' ') {

                char c = str.charAt(i);

                if (!Character.isLetter(c)) {
                    isValid = false;
                }

                i++;
            }
            if (isValid) {
                count++;
            }
        }

        System.out.printf("số từ hợp lệ là: %d\n", count);
    }
}