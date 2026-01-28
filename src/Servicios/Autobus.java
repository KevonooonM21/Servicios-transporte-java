/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

/**
 *
 * @author webon
 */
public class Autobus extends Transporte {

    private int numeroViajes;
    private double descuento;

    // Constructor sin parametros
    public Autobus() {
        // Vacio, Nada, No hay, No existe
        // Solo copie y pegue de taxi :)
        // Ahora copie de tren (:
    }
    // Constructor con parametros
    // No tan vacio
    public Autobus(String empresa, double tarifabase, int numeroViajes, double descuento) {
        super(empresa, tarifabase);
        this.numeroViajes = numeroViajes;
        this.descuento = descuento;
    }

    // Metodo que calcula la tarifa del viaje en autobus
    @Override
    public double calcularTarifa() {
        return tarifabase - (numeroViajes * descuento);
    }

    // Metodo que calcula el costo de este tranporte
    @Override
    public double costoFinal() {
        return calcularTarifa();
    }
    
    // Setters
    public void setNumeroViajes(int numeroViajes) {
        this.numeroViajes = numeroViajes;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuenento;
    }

//probinha
    // Metodo para mostrar la informmacion de esta clase
    @Override
    public void mostrarInformacion() {
        System.out.println("Autobus - Empresa: " + empresa);
        System.out.println("Tarifa base: " + tarifabase);
        System.out.println("Numero de viajes: " + numeroViajes);
        System.out.println("Descuento: " + descuento);
        System.out.println("Tarifa calculada: " + calcularTarifa());
        System.out.println("Costo final: " + costoFinal());
    }
}

