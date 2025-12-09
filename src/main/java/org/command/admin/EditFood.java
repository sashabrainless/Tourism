package org.command.admin;

import org.command.Command;
import org.model.food.Food;
import org.storage.DataStore;

import java.util.Scanner;

public class EditFood implements Command {

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть назву страви: ");
        String name = scanner.nextLine();

        for (Food f : DataStore.foods) {
            if (f.getName().equalsIgnoreCase(name)) {

                System.out.print("Нова назва: ");
                f.setName(scanner.nextLine());

                System.out.print("Алергени: ");
                f.setAllergens(scanner.nextLine());

                System.out.print("Інгредієнти: ");
                f.setIngredients(scanner.nextLine());

                System.out.print("Порція (г): ");
                f.setServing(Float.parseFloat(scanner.nextLine()));

                System.out.print("Калорії: ");
                f.setCalories(Float.parseFloat(scanner.nextLine()));

                System.out.print("Ціна: ");
                f.setPricePerDish(Float.parseFloat(scanner.nextLine()));

                System.out.println("Страву оновлено!");
                return;
            }
        }
        System.out.println("Страву не знайдено!");
    }

    @Override
    public String getDesc() {
        return "Редагувати страву";
    }
}