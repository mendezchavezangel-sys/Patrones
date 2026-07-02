package com.patrones.singleton;

import com.patrones.modelo.dulce.*;
import java.util.*;

public class InventarioDulces {
    
    // 1️⃣ Instancia única estática
    private static InventarioDulces instanciaUnica;
    
    // 2️⃣ Atributos de la clase
    private Map<String, Dulce> inventario;
    
    // 3️⃣ Constructor PRIVADO
    private InventarioDulces() {
        this.inventario = new HashMap<>();
        inicializarInventario();
        System.out.println("✅ Inventario único creado (Patrón Singleton)");
    }
    
    // 4️⃣ Método público para obtener la instancia única
    public static InventarioDulces obtenerInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new InventarioDulces();
        }
        return instanciaUnica;
    }
    
    // 5️⃣ Inicializar inventario con productos base
    private void inicializarInventario() {
        inventario.put("CH01", new Chocolate("CH01", "Carlos V", 15.50, 10, 
                                            "Chocolate con leche", 35, false));
        inventario.put("CH02", new Chocolate("CH02", "Hershey's", 18.00, 8, 
                                            "Chocolate", 40, true));
        inventario.put("CH03", new Chocolate("CH03", "Milka", 22.00, 5, 
                                            "Chocolate alpino", 45, false));
        
        inventario.put("GO01", new Gomita("GO01", "Panditas", 12.00, 15, 
                                         "Frutal", false, "Ositos"));
        inventario.put("GO02", new Gomita("GO02", "Vero Pica Fresa", 8.50, 20, 
                                         "Fresa picante", false, "Cubos"));
        inventario.put("GO03", new Gomita("GO03", "Skwinkles", 10.00, 12, 
                                         "Tamarindo", false, "Tiras"));
        
        inventario.put("PA01", new Paleta("PA01", "Vero Mango", 6.50, 30, 
                                         "Mango", true, "plástico"));
        inventario.put("PA02", new Paleta("PA02", "Chupa Chups", 11.00, 14, 
                                         "Cereza", false, "cartón"));
        inventario.put("PA03", new Paleta("PA03", "Rockaleta", 13.50, 10, 
                                         "Sandia", true, "plástico"));
    }
    
    // 6️⃣ Métodos del inventario
    public void mostrarInventario() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    🍬 CATÁLOGO DE DULCES 🍬                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════╝\n");
        
        inventario.values().stream()
            .filter(dulce -> dulce.getStock() > 0)
            .forEach(System.out::println);
    }
    
    public Dulce obtenerDulce(String id) {
        return inventario.get(id.toUpperCase());
    }
    
    public void reducirStockDulce(String id) {
        Dulce dulce = obtenerDulce(id);
        if (dulce != null) {
            if (dulce.getStock() > 0) {
                dulce.reducirStock(1);
                System.out.println("✅ Stock reducido: " + dulce.getNombre() + " | Stock actual: " + dulce.getStock());
            } else {
                System.out.println("❌ Producto agotado: " + dulce.getNombre());
            }
        } else {
            System.out.println("❌ Producto no encontrado con ID: " + id);
        }
    }
    
    public void reabastecerDulce(String id, int cantidad) {
        Dulce dulce = inventario.get(id.toUpperCase());
        if (dulce != null) {
            dulce.agregarStock(cantidad);
            System.out.printf("✅ Stock actualizado: %s ahora tiene %d unidades%n", 
                             dulce.getNombre(), dulce.getStock());
        } else {
            System.out.println("❌ Producto no encontrado");
        }
    }
    
    public Map<String, Dulce> obtenerInventarioCompleto() {
        return new HashMap<>(inventario);
    }
    
    public int contarProductosDisponibles() {
        return (int) inventario.values().stream()
            .filter(d -> d.getStock() > 0)
            .count();
    }
}