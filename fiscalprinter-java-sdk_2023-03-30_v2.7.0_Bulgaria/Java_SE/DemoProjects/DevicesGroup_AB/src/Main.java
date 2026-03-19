import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("DevicesGroup_AB");
        frame.setContentPane(new MainFormAB().paneMain);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      //  frame.setLocationRelativeTo(null);
        frame.pack();

        frame.setVisible(true);
    }
}
