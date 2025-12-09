package org.command.admin;

import org.command.Command;
import org.storage.DataStore;

public class AdminCheck implements Command {
    @Override
    public void execute() {
        if (!DataStore.isAdmin) {
            System.out.println("Доступ заборонено! Тільки адміністратор.");
            throw new RuntimeException("Access denied");
        }
        System.out.println("Доступ дозволено");
    }
}