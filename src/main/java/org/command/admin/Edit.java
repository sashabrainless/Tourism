package org.command.admin;

import org.command.Command;
import org.menu.EditMenu;

public class Edit implements Command {
    @Override
    public void execute() {
        AdminCheck check = new AdminCheck();
        check.execute();
        EditMenu menu = new EditMenu();
        menu.commandRegistration();
        menu.run();
    }

    @Override
    public String getDesc() {
        return "Редагування путівок";
    }
}
