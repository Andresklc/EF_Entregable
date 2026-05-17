import javax.swing.SwingUtilities;

public class app {
    public static void main(String[] args) {
         SwingUtilities.invokeLater(() -> {

            Interfaz frm =
                    new Interfaz();

            frm.setVisible(true);
        });
    }
}
