package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CBGV> dscb;
    public QLCB() {
        dscb = new ArrayList<>();
    }

    public void nhapTT(Scanner sc) {
        System.out.print("Nhap so luong can bo: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin can bo thu " + (i + 1) );
            CBGV cb = new CBGV();
            cb.nhap(sc);
            dscb.add(cb);
        }
    }

    public void hienThiDS() {
        System.out.println( "DANH SACH CAN BO");
        for (CBGV cb : dscb) {
            cb.hienthi();
            System.out.println("------------------------");
        }
    }

    public void inLuongTren8tr() {
        System.out.println("CAN BO CO LUONG THUC > 8,000,000");
        boolean found = false;
        for (CBGV cb : dscb) {
            if (cb.tinhLuongThuc_103() > 8000000) {
                cb.hienthi();
                System.out.println("------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co can bo nao co luong thuc > 8 trieu.");
        }
    }
}

