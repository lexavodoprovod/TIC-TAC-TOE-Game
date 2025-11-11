package org.example.tictactoe.graphics;

import org.example.tictactoe.commands.CheckBoardCommand;
import org.example.tictactoe.commands.CheckTiedCommand;
import org.example.tictactoe.images.CircleImage;
import org.example.tictactoe.images.CrossImage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class Editor {
    private JFrame frame;
    private JPanel panel;
    private JLayeredPane layeredPane;
    private JButton[] buttons= {
            new JButton(),
            new JButton(),
            new JButton(),
            new JButton(),
            new JButton(),
            new JButton(),
            new JButton(),
            new JButton(),
            new JButton(),
    };
    private JLabel winner;
    private CheckTiedCommand board;
    private Map<JButton, Boolean> checkCell = new HashMap<>();
    private Deque<String> romaOrMotya = new ArrayDeque<>();
    private Map<JButton, String> saveImageOnButton = new HashMap<>();



    public void init(){

            frame = new JFrame("Крестики нолики");
            frame.setSize(500, 500 );
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            layeredPane = new JLayeredPane();
            layeredPane.setPreferredSize(new Dimension(500, 500));

            panel = new JPanel(new GridLayout(3,3));

            CircleImage motyaImage = new CircleImage();
            CrossImage romaImage = new CrossImage();

            frame.add(panel);
            frame.setLocationRelativeTo(null);


            for(int i=0;i<9;i++){
                panel.add(buttons[i]);

            }

            Editor editor = this;
            for(JButton button: buttons){
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(!checkCell.containsKey(button)){
                            checkCell.put(button, true);
                        }
                        else{
                            checkCell.replace(button, false);
                        }

                        if(checkCell.get(button)){
                            if(romaOrMotya.isEmpty()){
                                button.setIcon(romaImage.getRoma());
                                saveImageOnButton.put(button, "roma");
                                romaOrMotya.push("roma");
                            }else{
                                button.setIcon(motyaImage.getMotya());
                                saveImageOnButton.put(button, "motya");
                                romaOrMotya.pop();
                            }
                        }

                        CheckBoardCommand check = new CheckBoardCommand(editor);
                        if(check.execute()==1){
//                            for(JButton deleteButton: buttons){
//                                deleteButton.setVisible(false);
//                            }
                            winner = new JLabel("First player WIN!!!");
                            costimizeText(winner);


                            System.out.println("First player WIN!!");
                        }else if(check.execute() == -1){
//                            for(JButton deleteButton: buttons){
//                                deleteButton.setVisible(false);
//                            }
                            winner = new JLabel("Second player WIN!!");
                            costimizeText(winner);

                            System.out.println("Second player WIN!!");
                        }else if(check.execute() == 0){
                            board = new CheckTiedCommand(editor);
                            if(board.hasTied()){
                                winner = new JLabel("NOBODY WIN!!");
                                costimizeText(winner);
                            }

                        }

                    }
                });
            }


            frame.setVisible(true);

    }


    public Map<JButton, Boolean> getCheckCell() {
        return checkCell;
    }

    public void setCheckCell(Map<JButton, Boolean> checkCell) {
        this.checkCell = checkCell;
    }

    public Map<JButton, String> getSaveImageOnButton() {
        return saveImageOnButton;
    }

    public void setSaveImageOnButton(Map<JButton, String> saveImageOnButton) {
        this.saveImageOnButton = saveImageOnButton;
    }

    public Deque<String> getRomaOrMotya() {
        return romaOrMotya;
    }

    public void setRomaOrMotya(Deque<String> romaOrMotya) {
        this.romaOrMotya = romaOrMotya;
    }

    public JButton[] getButtons() {
        return buttons;
    }

    public void costimizeText(JLabel winnerLabel){

        winnerLabel.setFont(new Font("Arial", Font.BOLD, 50));
        winnerLabel.setForeground(Color.RED);
        winnerLabel.setOpaque(true);
        winnerLabel.setBackground(Color.YELLOW);
        winnerLabel.setBounds(0, 0, 500, 500); // позиция и размер
        winnerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        winnerLabel.setVerticalAlignment(SwingConstants.CENTER);

        layeredPane.add(panel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(winnerLabel, JLayeredPane.PALETTE_LAYER);
        frame.add(layeredPane);

        JButton button = new JButton("RESTART GAME");
        button.setBounds(150, 60, 200, 50);
        button.addActionListener(e->{
            frame.dispose();
            new Editor().init();
        });
        layeredPane.add(button, JLayeredPane.DRAG_LAYER);

    }
}
