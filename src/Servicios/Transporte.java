/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

/**
 *
 * @author webon
 */
//superclase
public abstract class Transporte implements Pagable {
    protected String empresa;
    protected double tarifabase;
    
    // Constructor vacio
    public Transporte() {
        // Sin nada pa que jale bien
        // Profa, pongame 10
        // Son las dos de la mañana y aqui estoy
        // Ya no esta tan vacio
    }

    
    // Constructor de nuestra clase empresa sin argumentos
    public Transporte(String Empresa, double tarifabase) {
        this.empresa = Empresa;
        this.tarifabase = tarifabase;
    }
    
    // Setters y Getters
    // Empresa
    public String getEmpresa() {
        return empresa;
    }
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    // Tarifa Base
    public double getTarifaBase() {
        return tarifabase;
    }
    public void setTarifaBase(double tarifabase) {
        this.tarifabase = tarifabase;
    }
    
    // Metodos Abstractos
    public abstract double calcularTarifa();
    public abstract void mostrarInformacion();
}
