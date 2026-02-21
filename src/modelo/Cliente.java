package modelo;

/**
 * Clase que representa un cliente del gimnasio Stron Gim
 */
public class Cliente {

    private int id;
    private String nombre;
    private String documento;
    private String telefono;
    private boolean activo;

    public Cliente(int id, String nombre, String documento, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.activo = true;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
