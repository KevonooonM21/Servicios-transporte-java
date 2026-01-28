/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

/**
 *
 * @author webon
 */
//kakona
public class Taxi extends Transporte {
    private double kilometros;
    private double recargoPorKm;

    // Constructor sin parametros
    public Taxi() {
        // Vacio, Nada, No hay, No existe
    }
    
    // Constructor con parametros
    public Taxi(String empresa, double tarifabase, double kilometros, double recargoPorKm) {
        super(empresa, tarifabase);
        this.kilometros = kilometros;
        this.recargoPorKm = recargoPorKm;
    }
    

    // Metodo que calcula la tarifa del viaje en taxi
    @Override
    public double calcularTarifa() {
        return tarifabase + (kilometros * recargoPorKm);
    }

    @Override
    public double costoFinal() {
        return calcularTarifa();
    }
    
    // Setters
    public void setKilometros(double kilometros) {
        this.kilometros = kilometros;
    }

    public void setRecargoPorKm(double recargoPorKm) {
        this.recargoPorKm = recargoPorKm;
    }

    // Metodo para mostrar la informmacion de esta clase
    @Override
    public void mostrarInformacion() {
        System.out.println("Taxi - Empresa: " + empresa);
        System.out.println("Tarifa base: " + tarifabase);
        System.out.println("Kilometros: " + kilometros);
        System.out.println("Recargo por km: " + recargoPorKm);
        System.out.println("Tarifa calculada: " + calcularTarifa());
        System.out.println("Costo final: " + costoFinal());
    }
}
