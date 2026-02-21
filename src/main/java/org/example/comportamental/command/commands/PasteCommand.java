package org.example.comportamental.command.commands;

import org.example.comportamental.command.abstrac.ICommand;

public class PasteCommand implements ICommand {
    @Override
    public void execute() {
        System.out.println("Colando texto TESTE");
    }
}
