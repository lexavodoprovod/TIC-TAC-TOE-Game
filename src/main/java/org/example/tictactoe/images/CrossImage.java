package org.example.tictactoe.images;

import javax.swing.*;
import java.awt.*;

public class CrossImage extends JLabel {
    private ImageIcon image;
    private ImageIcon roma;
    private Image scaleImage;
    public ImageIcon getRoma(){
        image = new ImageIcon(getClass().getResource("/cross.png"));
        scaleImage = image.getImage().getScaledInstance(180,180, Image.SCALE_SMOOTH);
        roma = new ImageIcon(scaleImage);
        return roma;
    }
}
