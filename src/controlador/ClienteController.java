package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;

/**
 * Controlador que maneja la lógica de clientes
 */
public class ClienteController {

    private List<Cliente> clientes = new ArrayList<>();

    public void agregarCliente(Cliente cliente) {
        // VALIDACIÓN PARA EVIDENCIA GA7-AA5-EV03
        if (cliente.getNombre().trim().isEmpty() || cliente.getDocumento().isEmpty()) {
            System.out.println("Error: No se puede registrar un cliente con datos vacíos.");
        } else {
            clientes.add(cliente);
            System.out.println("Cliente " + cliente.getNombre() + " agregado con éxito.");
        }
    }

    public List<Cliente> listarClientes() {
        return clientes;
    }
}
