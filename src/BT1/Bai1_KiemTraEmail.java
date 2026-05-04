package BT1;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Bai1_KiemTraEmail {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao email: ");
        String email = scanner.nextLine().trim();

        Pattern pattern = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
        Matcher matcher = pattern.matcher(email);
        boolean result = matcher.matches();
        if(result){
            System.out.println("Email hop le");
        }
        else
        {
            System.out.println("Email khong hop le");
        }
    }
}
