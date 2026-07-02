package com.patrones.modelo.dulce;

public class Paleta extends Dulce {
    private boolean esConChile;
    private String tipoPalito;
    
    public Paleta(String id, String nombre, double precio, int stock, 
                  String sabor, boolean esConChile, String tipoPalito) {
        super(id, nombre, precio, stock, sabor);
        this.esConChile = esConChile;
        this.tipoPalito = tipoPalito;
    }
    
    // Constructor de copia para Prototype
    private Paleta(Paleta original) {
        super(original);
        this.esConChile = original.esConChile;
        this.tipoPalito = original.tipoPalito;
    }
    
    @Override
    public String obtenerTipoDulce() {
        return "Paleta";
    }
    
    @Override
    public String obtenerCaracteristicaEspecial() {
        return "Palito " + tipoPalito + (esConChile ? " | Con chile" : " | Dulce");
    }
    
    @Override
    public Dulce clonar() {
        System.out.println("📋 Clonando paleta: " + this.nombre);
        return new Paleta(this);
    }
    
    // Getters
    public boolean esConChile() { return esConChile; }
    public String getTipoPalito() { return tipoPalito; }
}