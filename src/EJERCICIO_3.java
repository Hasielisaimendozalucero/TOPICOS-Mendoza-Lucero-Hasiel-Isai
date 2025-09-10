import javax.swing.*;

public class EJERCICIO_3 {
    private JPanel panel1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField1;
    private JButton GUARDARButton;
    private JButton CANCELARButton;

    // Constructor que crea y muestra el JFrame
    public EJERCICIO_3() {
        JFrame frame = new JFrame("Ejercicio 3");
        frame.setContentPane(panel1);       // panel1 es el que diseñaste
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();                        // Ajusta el tamaño automáticamente
        frame.setLocationRelativeTo(null);   // Centra la ventana en la pantalla
        frame.setVisible(true);              // Muestra la ventana
    }

    // Método main para ejecutar la interfaz
    public static void main(String[] args) {
        new EJERCICIO_3();
    }


}
