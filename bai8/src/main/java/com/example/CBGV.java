package com.example;

import java.util.Scanner;

public class CBGV extends Nguoi {
    private double Luongcung_103;
    private double Thuong_103;
    private double Phat_103;
    private double Luongthuc_103;

    public CBGV() {
        super();
    }
    public CBGV(String Hoten, java.time.LocalDate Ngaysinh, String Quequan,
                double Luongcung_103, double Thuong_103, double Phat_103) {
        super(Hoten, Ngaysinh, Quequan);
        this.Luongcung_103 = Luongcung_103;
        this.Thuong_103 = Thuong_103;
        this.Phat_103 = Phat_103;
        this.Luongthuc_103 = tinhLuongThuc_103();
    }

    public void nhap(Scanner sc) {
        super.nhap(sc); 

        System.out.print("Nhap luong cung: ");
        Luongcung_103 = sc.nextDouble();

        System.out.print("Nhap tien thuong: ");
        Thuong_103 = sc.nextDouble();

        System.out.print("Nhap tien phat: ");
        Phat_103 = sc.nextDouble();

        Luongthuc_103 = tinhLuongThuc_103();

        sc.nextLine(); 
    }

    public double tinhLuongThuc_103() {
        return Luongcung_103 + Thuong_103 - Phat_103;
    }
    public void hienthi() {
        super.hienthi(); 
        System.out.println("Luong cung : " + Luongcung_103);
        System.out.println("Thuong     : " + Thuong_103);
        System.out.println("Phat       : " + Phat_103);
        System.out.println("Luong thuc : " + Luongthuc_103);
    }
}

