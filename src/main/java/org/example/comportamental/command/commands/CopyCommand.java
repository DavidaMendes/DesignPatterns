package org.example.comportamental.command.commands;

import org.example.comportamental.command.abstrac.ICommand;

public class CopyCommand implements ICommand {
    @Override
    public void execute() {
        System.out.println("Guardando texto [TESTE]");
    }
}
