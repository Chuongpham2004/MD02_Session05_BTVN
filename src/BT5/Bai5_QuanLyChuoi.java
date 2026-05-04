package BT5;

import java.util.Scanner;

public class Bai5_QuanLyChuoi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Moi ban nhap vao chuoi bat ky: ");
        String chuoiGoc = scanner.nextLine();
        int choice = 0;
        do {
            System.out.println("\n--- MENU XU LY CHUOI ---");
            System.out.println("1. Dem so ky tu(Hoa, Thuong, So, Dac biet)");
            System.out.println("2. In ra chuoi dao nguoc");
            System.out.println("3. Kiem tra chuoi co phai la palindrome hay khong");
            System.out.println("4. Chuan hoa chuoi");
            System.out.println("5. Thoat");
            System.out.println("Lua chon cua ban: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    int chuHoa = 0, chuThuong = 0, so = 0, kyTuDacBiet = 0;
                    for (int i = 0; i < chuoiGoc.length(); i++) {
                        char c = chuoiGoc.charAt(i);
                        if (Character.isUpperCase(c)) {
                            chuHoa++;
                        } else if (Character.isLowerCase(c)) {
                            chuThuong++;
                        } else if (Character.isDigit(c)) {
                            so++;
                        } else {
                            kyTuDacBiet++;
                        }
                    }
                    System.out.println("Chu hoa: " + chuHoa);
                    System.out.println("Chu thuong: " + chuThuong);
                    System.out.println("So: " + so);
                    System.out.println("So ky tu dac biet: " + kyTuDacBiet);
                    break;
                case 2:
                    System.out.println("\n--- CHUOI DAO NGUOC ---");
                    String chuoiDaoNguoc = new StringBuilder(chuoiGoc).reverse().toString();
                    System.out.println("Chuoi dao nguoc: " + chuoiDaoNguoc);
                    break;
                case 3:
                    System.out.println("\n--- KIEM TRA PALINDROME ---");
                    String daoNguoc = new StringBuilder().reverse().toString();

                    if (chuoiGoc.equalsIgnoreCase(daoNguoc)) {
                        System.out.println("Chuoi la palindrome");
                    } else {
                        System.out.println("Chuoi khong la palindrome");
                    }
                    break;
                case 4:
                    System.out.println("\n--- CHUAN HOA CHUOI ---");
                    if (chuoiGoc.trim().isEmpty()) {
                        System.out.println("Chuoi rong, khong the chuan hoa.");
                    } else {
                        String[] tu = chuoiGoc.trim().split("\\s+");
                        StringBuilder chuanHoa = new StringBuilder();
                        for (String t : tu) {
                            if (!t.isEmpty()) {
                                chuanHoa.append(Character.toUpperCase(t.charAt(0)))
                                        .append(t.substring(1).toLowerCase())
                                        .append(" ");
                            }
                        }
                        System.out.println("Chuoi sau khi chuan hoa: " + chuanHoa.toString().trim());
                    }
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh. Cam on ban da su dung!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        } while (choice != 5);
    }
}
