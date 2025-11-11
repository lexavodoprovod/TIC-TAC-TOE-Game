package org.example.tictactoe.images;

import javax.swing.*;
import java.awt.*;

public class CircleImage extends JLabel {
    private ImageIcon image;
    private ImageIcon motya;
    private Image scaleImage;
    public ImageIcon getMotya(){
        image = new ImageIcon(getClass().getResource("/circle.png"));
        scaleImage = image.getImage().getScaledInstance(180,180, Image.SCALE_SMOOTH);
        motya = new ImageIcon(scaleImage);
        return motya;
    }
}
