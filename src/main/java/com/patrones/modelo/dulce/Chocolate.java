package com.patrones.modelo.dulce;

public class Chocolate extends Dulce {
    private int porcentajeCacao;
    private boolean tieneNueces;
    
    public Chocolate(String id, String nombre, double precio, int stock, 
                     String sabor, int porcentajeCacao, boolean tieneNueces) {
        super(id, nombre, precio, stock, sabor);
        this.porcentajeCacao = porcentajeCacao;
        this.tieneNueces = tieneNueces;
    }
    
    // Constructor de copia para Prototype
    private Chocolate(Chocolate original) {
        super(original);
        this.porcentajeCacao = original.porcentajeCacao;
        this.tieneNueces = original.tieneNueces;
    }
    
    @Override
    public String obtenerTipoDulce() {
        return "Chocolate";
    }
    
    @Override
    public String obtenerCaracteristicaEspecial() {
        return porcentajeCacao + "% cacao" + (tieneNueces ? " con nueces" : "");
    }
    
    @Override
    public Dulce clonar() {
        System.out.println("📋 Clonando chocolate: " + this.nombre);
        return new Chocolate(this);
    }
    
    // Getters
    public int getPorcentajeCacao() { return porcentajeCacao; }
    public boolean tieneNueces() { return tieneNueces; }
}