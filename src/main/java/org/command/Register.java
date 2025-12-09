package org.command;

import org.storage.DataStore;

import java.util.Scanner;

public class Register implements Command {

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        String password  = "12345";

        System.out.print("Введіть ім'я користувача: ");
        String name = sc.nextLine();

        DataStore.currentUser = name;

        if (name.equalsIgnoreCase("admin")) {
            System.out.print("Введіть пароль: ");
            String login = sc.nextLine();
            if (login.equals(password)) {
                DataStore.isAdmin = true;
                System.out.println("Вхід як адміністратор");
            }
            else {
                DataStore.isAdmin = false;
                System.out.println("Вхід як користувач");
            }
        } else {
            DataStore.isAdmin = false;
            System.out.println("Вхід як користувач");
        }
    }

    @Override
    public String getDesc() {
        return "Вхід";
    }
}