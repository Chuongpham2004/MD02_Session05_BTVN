package BT6;

import java.util.Arrays;
import java.util.Scanner;

public class Bai6_QuanLySinhVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] danhSachSV = new String[100];
        int soLuongSV = 0;

        int choice = 0;
        do {
            System.out.println("\n--- MENU QUAN LY SINH VIEN ---");
            System.out.println("1. Them ten sinh vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim ten sinh vien chua tu khoa");
            System.out.println("4. Dem so sinh vien co ten bat dau bang chu cai nhap vao");
            System.out.println("5. Sap xep danh sach ten theo thu tu A-Z");
            System.out.println("6. Thoat");
            System.out.println("Lua chon cua ban: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    if (soLuongSV < danhSachSV.length) {
                        System.out.println("Nhap ten sinh vien muon them: ");
                        String tenMoi = scanner.nextLine().trim();
                        if (!tenMoi.isEmpty()) {
                            danhSachSV[soLuongSV] = tenMoi;
                            soLuongSV++;
                            System.out.println("Da them ten sinh vien: " + tenMoi);
                        } else {
                            System.out.println("Ten sinh vien khong duoc de trong.");
                        }
                    } else {
                        System.out.println("Danh sach sinh vien da day, khong the them.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- DANH SACH SINH VIEN ---");
                    if(soLuongSV == 0){
                        System.out.println("Khong co sinh vien nao trong danh sach.");
                    }else{
                        for(int i = 0;i<soLuongSV;i++){
                            System.out.println((i+1) + ". " + danhSachSV[i]);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhap tu khoa can tim: ");
                    String tuKhoa = scanner.nextLine();
                    boolean timThay = false;

                    System.out.println("\n--- KET QUA TIM KIEM ---");
                    for(int i = 0;i<soLuongSV;i++){
                        if(danhSachSV[i].toLowerCase().contains(tuKhoa)){
                            System.out.println((i+1) + ". " + danhSachSV[i]);
                            timThay = true;
                        }
                    }
                    if(!timThay){
                        System.out.println("Khong tim thay sinh vien nao chua tu khoa: " + tuKhoa);
                    }
                    break;
                case 4:
                    System.out.print("Nhap chu cai bat dau: ");
                    String chuCai = scanner.nextLine().trim().toLowerCase();

                    if(chuCai.length() != 1){
                        System.out.println("Vui long nhap mot chu cai duy nhat.");
                    }else{
                        int count = 0;
                        for(int i = 0;i<soLuongSV;i++){
                            if(danhSachSV[i].toLowerCase().startsWith(chuCai)){
                                count++;
                            }
                        }
                        System.out.println("So sinh vien co ten bat dau bang '" + chuCai + "': " + count);
                    }
                    break;
                case 5:
                    if(soLuongSV > 0){
                        Arrays.sort(danhSachSV,0,soLuongSV);
                        System.out.println("Danh sach ten sinh vien da duoc sap xep theo thu tu A-Z.");
                        System.out.println("Bam phim 2 de xem lai danh sach.");
                    }else{
                        System.out.println("Khong co sinh vien nao trong danh sach de sap xep.");
                    }
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh. Cam on ban da su dung!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        } while (choice != 6);
    }
}
