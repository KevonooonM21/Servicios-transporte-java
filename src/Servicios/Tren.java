/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

/**
 *
 * @author webon
 */
public class Tren extends Transporte {
    private String clase;
    private double factorClase;

    // Constructor sin parametros
    public Tren() {
        // Vacio, Nada, No hay, No existe
        // Solo copie y pegue de taxi :)
    }
    // Constructor con parametros
    // No esta vacio
    public Tren(String empresa, double tarifabase, String clase, double factorClase) {
        super(empresa, tarifabase);
        this.clase = clase;
        this.factorClase = factorClase;
    }
    
    // Metodo que calcula la tarifa del viaje en tren
    @Override
    public double calcularTarifa() {
        return tarifabase * factorClase;
    }

    // Metodo que calcula el consto de este tranporte
    @Override
    public double costoFinal() {
        return calcularTarifa();
    }
    
    // Setters
    public void setClase(String clase) {
        this.clase = clase;
    }

    public void setFactorClase(double factorClase) {
        this.factorClase = factorClase;
    }

    // Metodo para mostrar la informmacion de esta clase
    @Override
    public void mostrarInformacion() {
        System.out.println("Tren - Empresa: " + empresa);
        System.out.println("Tarifa base: " + tarifabase);
        System.out.println("Clase: " + clase);
        System.out.println("Factor de clase: " + factorClase);
        System.out.println("Tarifa calculada: " + calcularTarifa());
        System.out.println("Costo final: " + costoFinal());
    }
}
