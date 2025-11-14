package com.restaurante.service;

import com.restaurante.dto.MenuItemDTO;
import com.restaurante.factory.MenuFactory;
import com.restaurante.modelo.MenuItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MenuService {
    private Map<String, MenuItem> menuItems;

    public MenuService() {
        this.menuItems = new ConcurrentHashMap<>();
        cargarMenuInicial();
    }

    private void cargarMenuInicial() {
        // Menú inicial por defecto
        agregarItem("1", "Hamburguesa Clásica", "Hamburguesa con carne, lechuga, tomate y queso", 15.99, "PLATO");
        agregarItem("2", "Pizza Margarita", "Pizza con tomate, mozzarella y albahaca", 18.99, "PLATO");
        agregarItem("3", "Pasta Carbonara", "Pasta con salsa carbonara", 16.99, "PLATO");
        agregarItem("4", "Coca Cola", "Refresco de cola", 3.99, "BEBIDA");
        agregarItem("5", "Agua", "Agua embotellada", 2.99, "BEBIDA");
        agregarItem("6", "Tiramisú", "Postre italiano", 8.99, "POSTRE");
        agregarItem("7", "Helado", "Helado de vainilla", 6.99, "POSTRE");
    }

    public void agregarItem(String id, String nombre, String descripcion, double precio, String tipo) {
        MenuItem item = MenuFactory.createMenuItem(nombre, descripcion, precio);
        menuItems.put(id, item);
    }

    public List<MenuItemDTO> obtenerMenu() {
        List<MenuItemDTO> menuDTO = new ArrayList<>();
        for (Map.Entry<String, MenuItem> entry : menuItems.entrySet()) {
            MenuItem item = entry.getValue();
            MenuItemDTO dto = new MenuItemDTO();
            dto.setId(entry.getKey());
            dto.setNombre(item.getNombre());
            dto.setDescripcion(item.getDescripcion());
            dto.setPrecio(item.getPrecio());
            dto.setTipo("PLATO"); // Por defecto
            menuDTO.add(dto);
        }
        return menuDTO;
    }

    public MenuItem getItemById(String id) {
        return menuItems.get(id);
    }

    public void actualizarMenu(List<MenuItemDTO> nuevosItems) {
        menuItems.clear();
        for (MenuItemDTO dto : nuevosItems) {
            MenuItem item = MenuFactory.createMenuItem(dto.getNombre(), dto.getDescripcion(), dto.getPrecio());
            menuItems.put(dto.getId(), item);
        }
    }
}

