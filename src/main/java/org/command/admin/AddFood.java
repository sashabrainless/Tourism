package org.command.admin;

import org.command.Command;
import org.model.food.Food;
import org.model.transport.Ship;
import org.model.transport.Transport;
import org.storage.DataStore;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddFood implements Command {

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Назва страви: ");
        String name = scanner.nextLine();

        System.out.print("Алергени: ");
        String allergens = scanner.nextLine();

        System.out.print("Склад: ");
        String ingredients = scanner.nextLine();

        System.out.print("Порція (г): ");
        float serving = scanner.nextFloat();

        System.out.print("Калорії: ");
        float calories = scanner.nextFloat();

        System.out.print("Ціна: ");
        float price = scanner.nextFloat();

        Food food = new Food(name, allergens, ingredients, serving, calories, price);
        DataStore.foods.add(food);

        System.out.println("Страву додано!");
    }

    @Override
    public String getDesc() {
        return "Додати страву";
    }
}