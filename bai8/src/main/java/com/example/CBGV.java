package com.example;

import java.util.Scanner;

public class CBGV extends Nguoi {
    private double Luongcung;
    private double Thuong;
    private double Phat;
    private double Luongthuc;

    public CBGV() {
        super();
    }
    public CBGV(String Hoten, java.time.LocalDate Ngaysinh, String Quequan,
                double Luongcung, double Thuong, double Phat) {
        super(Hoten, Ngaysinh, Quequan);
        this.Luongcung = Luongcung;
        this.Thuong = Thuong;
        this.Phat = Phat;
        this.Luongthuc = tinhLuongThuc();
    }

    public void nhap(Scanner sc) {
        super.nhap(sc); 

        System.out.print("Nhap luong cung: ");
        Luongcung = sc.nextDouble();

        System.out.print("Nhap tien thuong: ");
        Thuong = sc.nextDouble();

        System.out.print("Nhap tien phat: ");
        Phat = sc.nextDouble();

        Luongthuc = tinhLuongThuc();

        sc.nextLine(); 
    }

    public double tinhLuongThuc() {
        return Luongcung + Thuong - Phat;
    }
    public void hienthi() {
        super.hienthi(); 
        System.out.println("Luong cung : " + Luongcung);
        System.out.println("Thuong     : " + Thuong);
        System.out.println("Phat       : " + Phat);
        System.out.println("Luong thuc : " + Luongthuc);
    }
}

