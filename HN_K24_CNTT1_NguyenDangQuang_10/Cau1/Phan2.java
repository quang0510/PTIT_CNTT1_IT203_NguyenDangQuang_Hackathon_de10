package HN_K24_CNTT1_NguyenDangQuang_10.Cau1;

import java.util.Scanner;

public class Phan2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập chuỗi : ");
        String str = sc.nextLine();

        if (str.isEmpty()) {
            System.out.println("không được để trống");
            return;
        }

        int i = 0;

        while (i < str.length()) {

            // bỏ qua khoảng trắng
            while (i < str.length() && str.charAt(i) == ' ') {
                i++;
            }

            if (i >= str.length()){
                break;
            }

            String word = "";

            boolean isValid = true;

            while (i < str.length() && str.charAt(i) != ' ') {

                char c = str.charAt(i);

                if (!Character.isLetter(c)) {
                    isValid = false;
                }
                word += c;
                i++;
            }

            // nếu từ hợp lệ thì viết lại
            if (isValid && word.length() > 0) {

                String result = word.substring(0,1).toUpperCase() + word.substring(1).toLowerCase();

                System.out.println(result);
            }
        }
    }
}