package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Nguoi {
    private String Hoten;
    private LocalDate Ngaysinh;
    private String Quequan;

    public Nguoi() {
    }
    public Nguoi(String Hoten,LocalDate Ngaysinh , String  Quequan){
        this.Hoten=Hoten;
        this.Ngaysinh=Ngaysinh;
        this.Quequan=Quequan;
        

    }
    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        Hoten = sc.nextLine();

        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String ngaysinhstr=sc.nextLine();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Ngaysinh = LocalDate.parse(ngaysinhstr,formatter);

        System.out.print("Nhap que quan: ");
        Quequan = sc.nextLine();
    }

    public void hienthi() {
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Ho ten    : " + Hoten);
        System.out.println("Ngay sinh : " + Ngaysinh.format(formatter));
        System.out.println("Que quan  : " + Quequan);
    }
}

