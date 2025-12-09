package org.command;

public interface Command {
    void execute();

    default String getDesc() {
        return "Опис відсутній";
    }
}
