package org.example.tictactoe.commands;

import org.example.tictactoe.graphics.Editor;

import javax.swing.*;

public class CheckTiedCommand {

    private Editor editor;

    public CheckTiedCommand(Editor editor) {
        this.editor = editor;
    }


    public boolean hasTied() {
        for(JButton button: editor.getButtons()){
            String name = editor.getSaveImageOnButton().get(button);
            if(name == null){
                return false;
            }
        }
        return true;
    }
}
