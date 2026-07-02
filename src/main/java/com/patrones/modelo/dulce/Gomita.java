package com.patrones.modelo.dulce;

public class Gomita extends Dulce {
    private boolean esSinAzucar;
    private String forma;
    
    public Gomita(String id, String nombre, double precio, int stock, 
                  String sabor, boolean esSinAzucar, String forma) {
        super(id, nombre, precio, stock, sabor);
        this.esSinAzucar = esSinAzucar;
        this.forma = forma;
    }
    
    // Constructor de copia para Prototype
    private Gomita(Gomita original) {
        super(original);
        this.esSinAzucar = original.esSinAzucar;
        this.forma = original.forma;
    }
    
    @Override
    public String obtenerTipoDulce() {
        return "Gomita";
    }
    
    @Override
    public String obtenerCaracteristicaEspecial() {
        return "Forma: " + forma + (esSinAzucar ? " (sin azúcar)" : "");
    }
    
    @Override
    public Dulce clonar() {
        System.out.println("📋 Clonando gomita: " + this.nombre);
        return new Gomita(this);
    }
    
    // Getters
    public boolean esSinAzucar() { return esSinAzucar; }
    public String getForma() { return forma; }
}