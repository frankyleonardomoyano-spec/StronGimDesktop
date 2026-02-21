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
        clientes.add(cliente);
    }

    public List<Cliente> listarClientes() {
        return clientes;
    }
}
