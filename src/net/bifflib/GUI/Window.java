package net.bifflib.GUI;

import javax.swing.*;
import java.awt.*;

public class Window {
    public static JFrame makeWindow(int width, int height, String title, Image favicon){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width,height);
        frame.setTitle(title);
        frame.setIconImage(favicon);
        return frame;
    }
    public static JFrame makeWindow(int width, int height, String title, Image favicon, Color color){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width,height);
        frame.setTitle(title);
        frame.setIconImage(favicon);
        frame.getContentPane().setBackground(color);
        return frame;
    }
}
