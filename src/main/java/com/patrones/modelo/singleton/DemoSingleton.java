package com.patrones.singleton;

import com.patrones.modelo.dulce.Dulce;

public class DemoSingleton {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║           🔵 DEMOSTRACIÓN PATRÓN SINGLETON 🔵                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
        
        System.out.println("📌 OBJETIVO: Garantizar una única instancia del inventario\n");
        
        // ═══════════════════════════════════════════════════════════════
        // 1️⃣ Obtener primera instancia
        // ═══════════════════════════════════════════════════════════════
        System.out.println("--- Paso 1: Obtener primera instancia ---");
        InventarioDulces inventario1 = InventarioDulces.obtenerInstancia();
        inventario1.mostrarInventario();
        
        // ═══════════════════════════════════════════════════════════════
        // 2️⃣ Realizar venta en inventario1
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n--- Paso 2: Realizar venta en inventario1 ---");
        Dulce chocolate = inventario1.obtenerDulce("CH01");
        System.out.println("Producto seleccionado: " + chocolate.getNombre());
        System.out.println("Stock antes de venta: " + chocolate.getStock());
        
        inventario1.reducirStockDulce("CH01");
        System.out.println("Stock después de venta: " + chocolate.getStock());
        
        // ═══════════════════════════════════════════════════════════════
        // 3️⃣ Obtener "otra" instancia
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n--- Paso 3: Obtener 'segunda' instancia ---");
        InventarioDulces inventario2 = InventarioDulces.obtenerInstancia();
        
        System.out.println("¿Se creó una nueva instancia? NO (no hay mensaje de creación)");
        
        // ═══════════════════════════════════════════════════════════════
        // 4️⃣ Verificar en inventario2
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n--- Paso 4: Verificar cambios en inventario2 ---");
        Dulce chocolateInventario2 = inventario2.obtenerDulce("CH01");
        System.out.println("Stock en inventario2: " + chocolateInventario2.getStock());
        
        // ═══════════════════════════════════════════════════════════════
        // 5️⃣ Comprobar que son la MISMA instancia
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n--- Paso 5: Comprobar igualdad de instancias ---");
        System.out.println("¿inventario1 == inventario2? " + (inventario1 == inventario2));
        System.out.println("Dirección memoria inventario1: " + System.identityHashCode(inventario1));
        System.out.println("Dirección memoria inventario2: " + System.identityHashCode(inventario2));
        
        // ═══════════════════════════════════════════════════════════════
        // 6️⃣ Modificación en inventario2 afecta a inventario1
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n--- Paso 6: Modificar en inventario2 ---");
        inventario2.reducirStockDulce("CH01");
        
        System.out.println("Stock en inventario1: " + inventario1.obtenerDulce("CH01").getStock());
        System.out.println("Stock en inventario2: " + inventario2.obtenerDulce("CH01").getStock());
        
        // ═══════════════════════════════════════════════════════════════
        // 7️⃣ Resumen de ventajas
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ✅ VENTAJAS DEL SINGLETON                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║ • Garantiza UNA sola instancia del inventario                  ║");
        System.out.println("║ • Todos los componentes ven los mismos datos                   ║");
        System.out.println("║ • Evita inconsistencias de stock                               ║");
        System.out.println("║ • Punto de acceso global controlado                            ║");
        System.out.println("║ • Ahorro de memoria (no instancias duplicadas)                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
}