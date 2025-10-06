package app.models;

/**
 * Cliente extiende Usuario (ejemplo de herencia).
 */
public class Cliente extends Usuario {
    private String direccion;

    public Cliente(String id, String nombre, String email, String direccion) {
        super(id, nombre, email);
        this.direccion = direccion;
    }

    public String getDireccion() { return direccion; }

    @Override
    public String toString() {
        return String.format("%s, direccion: %s", super.toString(), direccion);
    }
}
