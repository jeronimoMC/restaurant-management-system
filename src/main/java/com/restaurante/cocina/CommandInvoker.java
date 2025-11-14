package com.restaurante.cocina;

import java.util.ArrayList;
import java.util.List;

/**
 * Invocador de comandos
 * Patrón Command
 */
public class CommandInvoker {
    private List<OrderCommand> queue;

    public CommandInvoker() {
        this.queue = new ArrayList<>();
    }

    public void addCommand(OrderCommand command) {
        queue.add(command);
    }

    public void executeAll() {
        for (OrderCommand command : queue) {
            command.execute();
        }
        queue.clear();
    }
}

