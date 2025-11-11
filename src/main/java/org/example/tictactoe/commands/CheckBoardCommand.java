package org.example.tictactoe.commands;

import org.example.tictactoe.graphics.Editor;

import javax.swing.*;
import java.util.Map;

public class CheckBoardCommand {
    private Editor editor;
    private JButton[][] board = new JButton[3][3];
    private int res;

    public CheckBoardCommand(Editor editor) {
        this.editor = editor;
    }


    public int execute() {
        JButton[] buttons = editor.getButtons();
        int index = 0;
        for(int i=0; i<3; i++) {
            for(int j = 0; j < 3; j++) {
                board[i][j] = buttons[index++];

            }
        }


//        if(hasWon(board).equals("roma")){
//            res = 1;
//        }else if(hasWon(board).equals("motya")){
//            res = -1;
//        }else if(hasWon(board).equals("nobody")){
//            res = 0;
//        }
        switch(hasWon(board)){
            case "roma" -> res = 1;
            case "motya" -> res = -1;
            case "nobody" -> res = 0;
        }
        return res;

    }

    public String hasWon(JButton[][] board){
        //Row
        for(int i = 0; i<3; i++){
            if(editor.getSaveImageOnButton().get(board[i][0])
                    ==editor.getSaveImageOnButton().get(board[i][1])
                    &&
                    editor.getSaveImageOnButton().get(board[i][1])
                    ==editor.getSaveImageOnButton().get(board[i][2])
                    &&
                    editor.getSaveImageOnButton().get(board[i][0]) != null){
                return editor.getSaveImageOnButton().get(board[i][0]) ;
            }
        }

        //Col
        for(int j = 0; j<3; j++){
            if(editor.getSaveImageOnButton().get(board[0][j])
                    ==editor.getSaveImageOnButton().get(board[1][j])
                    &&
                    editor.getSaveImageOnButton().get(board[1][j])
                            ==editor.getSaveImageOnButton().get(board[2][j])
                    &&
                    editor.getSaveImageOnButton().get(board[0][j]) != null){
                return editor.getSaveImageOnButton().get(board[0][j]) ;
            }
        }

        //Diagonals
        if(editor.getSaveImageOnButton().get(board[0][0])
                ==editor.getSaveImageOnButton().get(board[1][1])
                &&
                editor.getSaveImageOnButton().get(board[1][1])
                        ==editor.getSaveImageOnButton().get(board[2][2])
                &&
                editor.getSaveImageOnButton().get(board[0][0]) != null){
            return editor.getSaveImageOnButton().get(board[0][0]) ;
        }

        if(editor.getSaveImageOnButton().get(board[0][2])
                ==editor.getSaveImageOnButton().get(board[1][1])
                &&
                editor.getSaveImageOnButton().get(board[1][1])
                        ==editor.getSaveImageOnButton().get(board[2][0])
                &&
                editor.getSaveImageOnButton().get(board[0][2]) != null){
            return editor.getSaveImageOnButton().get(board[0][2]) ;
        }


        return "nobody";
    }
}
