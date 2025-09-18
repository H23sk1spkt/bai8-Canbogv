package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QLCB ql = new QLCB();
        int chon;

        do {
            System.out.println("1. Nhap danh sach can bo");
            System.out.println("2. Hien thi danh sach can bo");
            System.out.println("3. In can bo co luong thuc > 8 trieu");

            chon = sc.nextInt();
            sc.nextLine(); 

            switch (chon) {
                case 1:
                    ql.nhapTT(sc);
                    break;
                case 2:
                    ql.hienThiDS();
                    break;
                case 3:
                    ql.inLuongTren8tr();
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Moi chon lai!");
                    break;
            }
        } while (chon != 0);
    }
}
