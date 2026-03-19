import javax.swing.*;

public class Main {
    public static final int WIDTH = 440;//Any Size
    public static final int HEIGHT = 840;//Any Size
    public static void main(String[] args) {
        JFrame frame = new JFrame("DevicesGroup_C");
        frame.setContentPane(new MainForm().paneMain);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setLocationRelativeTo(null);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(WIDTH, HEIGHT);
    }
}
