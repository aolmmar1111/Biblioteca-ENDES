package biblioteca;

public class Usuario {

    private String nombre;
    private int edad;
    private boolean sancionado;

    public Usuario(String nombre, int edad, boolean sancionado) {
        this.nombre = nombre;
        this.edad = edad;
        this.sancionado = sancionado;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public boolean isSancionado() {
        return sancionado;
    }
}
