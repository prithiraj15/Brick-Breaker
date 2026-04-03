package BrickBreaker;

import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        frame.setBounds(10, 10, 700, 600);
        frame.setResizable(false);
        // Exit the JVM when the window is closed (prevents the app from continuing to run)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new GamePlay());
        frame.setVisible(true);
    }
}
