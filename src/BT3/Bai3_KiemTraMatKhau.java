package BT3;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Bai3_KiemTraMatKhau {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao mat khau: ");
        String password = scanner.nextLine();
        Pattern pattern = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");
        Matcher matcher = pattern.matcher(password);
        if(matcher.matches()){
            System.out.println("Mat khau hop le!Bao mat rat tot");
        }else{
            System.out.println("Mat khau YEU hoac KHONG HOP LE.");
            System.out.println("Goi y: Mat khau phai co it nhat 8 ky tu, bao gom chu hoa, chu thuong, so va ky tu dac biet.");
        }
    }
}
