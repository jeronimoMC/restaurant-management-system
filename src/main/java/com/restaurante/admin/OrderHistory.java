package com.restaurante.admin;

import com.restaurante.modelo.OrdenMemento;
import java.util.ArrayList;
import java.util.List;

/**
 * Caretaker para el patrón Memento
 * Gestiona el historial de órdenes
 */
public class OrderHistory {
    private List<OrdenMemento> mementos;

    public OrderHistory() {
        this.mementos = new ArrayList<>();
    }

    public void add(OrdenMemento memento) {
        mementos.add(memento);
    }

    public List<OrdenMemento> getAll() {
        return new ArrayList<>(mementos);
    }

    public OrdenMemento getById(String id) {
        return mementos.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}

