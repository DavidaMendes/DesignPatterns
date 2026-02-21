package org.example.comportamental.command;

import org.example.comportamental.command.entity.Editor;

public class Run {
    public static void main(String[] args) {
        Editor editor = new Editor();
        editor.copyEditor();
        editor.pasteEditor();
    }
}
