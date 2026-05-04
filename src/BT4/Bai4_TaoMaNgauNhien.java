package BT4;

import java.util.Random;
import java.util.Scanner;

public class Bai4_TaoMaNgauNhien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao do dai cua ma ngau nhien: ");
        int length = Integer.parseInt(scanner.nextLine());

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuffer maNgauNhien = new StringBuffer();

        for(int i = 0;i<length;i++){
            int viTriNgauNhien = random.nextInt(characters.length());//index
            char kyTuBocDuoc = characters.charAt(viTriNgauNhien);

            maNgauNhien.append(kyTuBocDuoc);
        }
        System.out.println("Ma ngau nhien duoc tao ra: " + maNgauNhien.toString());

        scanner.close();
    }
}
