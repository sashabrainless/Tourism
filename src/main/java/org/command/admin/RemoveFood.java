package org.command.admin;

import org.command.Command;
import org.storage.DataStore;

import java.util.Scanner;

public class RemoveFood implements Command {
    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Назва страви: ");
        String name = sc.nextLine();

        DataStore.foods.removeIf(f -> f.getName().equalsIgnoreCase(name));
        System.out.println("Страву видалено!");
    }

    @Override
    public String getDesc() {
        return "Видалити їжу";
    }
}