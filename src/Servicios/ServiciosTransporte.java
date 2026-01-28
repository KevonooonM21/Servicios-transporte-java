/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Servicios;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author webon
 * Este codigo solo se verifico una sola vez antes de ser enviado
 * cualquier duda, mejor guardarla
 * al final me ayudo un poco chat :p
 */
public class ServiciosTransporte {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Transporte> lista = new ArrayList<>();

        // Objetos con constructor
        System.out.println("TAXI");
        System.out.print("Empresa: ");
        String empTaxi1 = sc.nextLine();
        System.out.print("Tarifa base: ");
        double tarifaTaxi1 = sc.nextDouble();
        System.out.print("Kilómetros: ");
        double km1 = sc.nextDouble();
        System.out.print("Recargo por km: ");
        double recargo1 = sc.nextDouble();
        sc.nextLine();
        Taxi taxi1 = new Taxi(empTaxi1, tarifaTaxi1, km1, recargo1);
        
        System.out.println("AUTOBUS");
        System.out.print("Empresa: ");
        String empAutobus1 = sc.nextLine();
        System.out.print("Tarifa base: ");
        double tarifaAutobus1 = sc.nextDouble();
        System.out.print("Viajes realizados: ");
        int viajes1 = sc.nextInt();
        System.out.print("Descuento aplicado: ");
        double descuento1 = sc.nextDouble();
        sc.nextLine();
        Autobus bus1 = new Autobus(empAutobus1, tarifaAutobus1, viajes1, descuento1);
        
        System.out.println("TREN");
        System.out.print("Empresa: ");
        String empTren1 = sc.nextLine();
        System.out.print("Tarifa base: ");
        double tarifaTren1 = sc.nextDouble();
        System.out.print("Viajes realizados: ");
        String clase= sc.nextLine();
        System.out.print("Descuento aplicado: ");
        double factorClase = sc.nextDouble();
        sc.nextLine();
        Tren tren1 = new Tren(empTren1, tarifaTren1, clase, factorClase);

        // Objetos con setters
        Taxi taxi2 = new Taxi();
        System.out.println("TAXI 2");
        System.out.print("Empresa: ");
        taxi2.setEmpresa(sc.nextLine());
        System.out.print("Tarifa base: ");
        taxi2.setTarifaBase(sc.nextDouble());
        System.out.print("Kilometros: ");
        taxi2.setKilometros(sc.nextDouble());
        System.out.print("Recargo por km: ");
        taxi2.setRecargoPorKm(sc.nextDouble());
        sc.nextLine();

        Autobus bus2 = new Autobus();
        System.out.println("AUTOBUS 2");
        System.out.print("Empresa: ");
        bus2.setEmpresa(sc.nextLine());
        System.out.print("Tarifa base: ");
        bus2.setTarifaBase(sc.nextDouble());
        System.out.print("Numero de viajes: ");
        bus2.setNumeroViajes(sc.nextInt());
        System.out.print("Descuento: ");
        bus2.setDescuento(sc.nextDouble());
        sc.nextLine();
         
        Tren tren2 = new Tren();
        System.out.println("TREN 2");
        System.out.print("Empresa: ");
        tren2.setEmpresa(sc.nextLine());
        System.out.print("Tarifa base: ");
        tren2.setTarifaBase(sc.nextDouble());
        sc.nextLine();
        System.out.print("Clase: ");
        tren2.setClase(sc.nextLine());
        System.out.print("Factor de clase: ");
        tren2.setFactorClase(sc.nextDouble());
        sc.nextLine();

        // Agregar a lista
        lista.add(taxi1);
        lista.add(bus1);
        lista.add(tren1);
        lista.add(taxi2);
        lista.add(bus2);
        lista.add(tren2);

        // Mostrar informacion de 3 objetos
        taxi1.mostrarInformacion();
        bus1.mostrarInformacion();
        tren1.mostrarInformacion();

        // Mostrar con gettes de 3 objetos
        System.out.println("Empresa Taxi2: " + taxi2.getEmpresa());
        System.out.println("Tarifa base: " + taxi2.getTarifaBase());

        System.out.println("Empresa Bus2: " + bus2.getEmpresa());
        System.out.println("Tarifa base: " + bus2.getTarifaBase());

        System.out.println("Empresa Tren2: " + tren2.getEmpresa());
        System.out.println("Tarifa base: " + tren2.getTarifaBase());

        // ArrayList
        System.out.println("\nRECORRIENDO ARRAYLIST");
        for (Transporte t : lista) {
            t.mostrarInformacion();
        }

        sc.close();
    }
}

