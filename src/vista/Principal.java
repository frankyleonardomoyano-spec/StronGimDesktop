package vista;

import controlador.ClienteController;
import modelo.Cliente;

/**
 * Vista principal del sistema Stron Gim
 */
public class Principal {

    public static void main(String[] args) {

        ClienteController controller = new ClienteController();

        Cliente c1 = new Cliente(1, "Juan Pérez", "123456", "3001234567");
        controller.agregarCliente(c1);

        System.out.println("Clientes registrados en STRON GIM:");
        controller.listarClientes().forEach(c -> {
            System.out.println(c.getNombre() + " - " + c.getDocumento());
        });
    }
}
