package org.example.comportamental.command.entity;

import org.example.comportamental.command.abstrac.ICommand;
import org.example.comportamental.command.commands.CopyCommand;
import org.example.comportamental.command.commands.PasteCommand;

public class Editor {
    private final ICommand copyCommand;
    private final ICommand pasteCommand;

    public Editor() {
        this.copyCommand = new CopyCommand();
        this.pasteCommand = new PasteCommand();
    }

    public void copyEditor(){
        copyCommand.execute();
        System.out.println("Usando editor");
    }

    public void pasteEditor(){
        pasteCommand.execute();
        System.out.println("Usando editor");
    }
}
