
package gestorempleados;

public class GestorEmpleados {

    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(() -> {
            IGU ventana = new IGU();
            ventana.setVisible(true);
        });
    }
    
}
