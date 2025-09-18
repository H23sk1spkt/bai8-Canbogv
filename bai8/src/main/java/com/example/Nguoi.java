package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Nguoi {
    private String Hoten_103;
    private LocalDate Ngaysinh_103;
    private String Quequan_103;

    public Nguoi() {
    }
    public Nguoi(String Hoten_103,LocalDate Ngaysinh_103 , String  Quequan_103){
        this.Hoten_103=Hoten_103;
        this.Ngaysinh_103=Ngaysinh_103;
        this.Quequan_103=Quequan_103;
        

    }
    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        Hoten_103 = sc.nextLine();

        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String ngaysinh_103str=sc.nextLine();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Ngaysinh_103 = LocalDate.parse(ngaysinh_103str,formatter);

        System.out.print("Nhap que quan: ");
        Quequan_103 = sc.nextLine();
    }

    public void hienthi() {
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Ho ten    : " + Hoten_103);
        System.out.println("Ngay sinh : " + Ngaysinh_103.format(formatter));
        System.out.println("Que quan  : " + Quequan_103);
    }
}

