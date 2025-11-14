package com.restaurante.config;

import com.restaurante.cocina.Kitchen;
import com.restaurante.cocina.Waiter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Inicializa el sistema con meseros registrados
 * para que el patrón Observer funcione correctamente
 */
@Component
public class InicializacionConfig implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        // Registrar meseros en la cocina (Observer pattern)
        Kitchen kitchen = Kitchen.getInstance();
        
        Waiter mesero1 = new Waiter(1, "Juan Pérez");
        Waiter mesero2 = new Waiter(2, "María García");
        Waiter mesero3 = new Waiter(3, "Carlos López");
        
        kitchen.addObserver(mesero1);
        kitchen.addObserver(mesero2);
        kitchen.addObserver(mesero3);
        
        System.out.println("✅ Sistema inicializado con " + kitchen.getObservers().size() + " mesero(s) registrado(s)");
    }
}

