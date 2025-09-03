public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            BancoGUI gui = new BancoGUI();
            gui.setVisible(true);
        });
    }
}
