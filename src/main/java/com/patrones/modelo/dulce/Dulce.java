package com.patrones.modelo.dulce;

public abstract class Dulce implements Cloneable {
    protected String id;
    protected String nombre;
    protected double precio;
    protected int stock;
    protected String sabor;
    
    // Constructor principal
    public Dulce(String id, String nombre, double precio, int stock, String sabor) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.sabor = sabor;
    }
    
    // Constructor de copia (para Prototype)
    protected Dulce(Dulce dulce) {
        this.id = dulce.id;
        this.nombre = dulce.nombre;
        this.precio = dulce.precio;
        this.stock = dulce.stock;
        this.sabor = dulce.sabor;
    }
    
    // Métodos abstractos
    public abstract String obtenerTipoDulce();
    public abstract String obtenerCaracteristicaEspecial();
    public abstract Dulce clonar();
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public String getSabor() { return sabor; }
    
    public void reducirStock(int cantidad) {
        if (this.stock < cantidad) {
            throw new IllegalStateException("Stock insuficiente");
        }
        this.stock -= cantidad;
    }
    
    public void agregarStock(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        this.stock += cantidad;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f (%s) | Stock: %d | %s", 
            id, nombre, precio, obtenerTipoDulce(), stock, obtenerCaracteristicaEspecial());
    }
}