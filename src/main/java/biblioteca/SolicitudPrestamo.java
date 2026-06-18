package biblioteca;

public class SolicitudPrestamo {

    private Usuario usuario;
    private Libro libro;

    public SolicitudPrestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }
}
