package src;
import utils.DBConnection;
import ui.MainFrame;
import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        // Ensure DB driver loaded
        DBConnection.init(); 
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
