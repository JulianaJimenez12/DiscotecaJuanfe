package org.example;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner Leerteclado=new Scanner(System.in);
        String verde="\u001B[32m";
        System.out.println(verde+"***Discoteca Perro Negro***");
        System.out.println("Bienvenido: 🐶");
        System.out.println("******************************");


        System.out.println("Graias por visitarnos, comenzaremos la reserva");
        System.out.println("digita tu documento de identificacion");
        String docuento= Leerteclado.nextLine();

        System.out.println("Digita tu año de nacimiento");
        Integer año= Leerteclado.nextInt();
        System.out.println("Digita tu mes de nacimiento");
        Integer mes=Leerteclado.nextInt();
        System.out.println("Digita tu dia de nacimiento");
        Integer dia= Leerteclado.nextInt();

        //Programando fechas:
        LocalDate fechaNacimiento=LocalDate.of(2022,12,7);
        LocalDate fechaHoy=LocalDate.now();
        Long dias=ChronoUnit.DAYS.between(fechaNacimiento,fechaHoy);
        Long meses=ChronoUnit.MONTHS.between(fechaNacimiento,fechaHoy);
        Long años=ChronoUnit.YEARS.between(fechaNacimiento,fechaHoy);

        System.out.println("Nacio en:"+fechaNacimiento);
        System.out.println("Hoy es:"+fechaHoy);

        System.out.println("En meses usted tiene:"+meses);
        System.out.println("En dias usted tiene:"+dias);
        System.out.println("En años usted tiene:"+años);
    }
}