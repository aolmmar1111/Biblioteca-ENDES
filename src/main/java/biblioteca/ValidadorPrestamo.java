package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class ValidadorPrestamo {

    public List<String> validar(SolicitudPrestamo solicitud) {
        Usuario usuario = solicitud.getUsuario();
        Libro libro = solicitud.getLibro();
        List<String> incidencias = new ArrayList<>();

        if (usuario.getNombre().isBlank()) {
            incidencias.add("El nombre esta vacio.");
        }

        if (usuario.getNombre().length() < 3) {
            incidencias.add("Nombre demasiado corto.");
        }

        if (usuario.getEdad() < 0) {
            incidencias.add("Edad negativa detectada.");
        }

        if (usuario.getEdad() > 120) {
            incidencias.add("Edad poco realista.");
        }

        if (libro.getCodigo().length() < 5) {
            incidencias.add("Codigo de libro demasiado corto.");
        }

        if (!libro.getCodigo().startsWith("LIB")) {
            incidencias.add("El codigo no empieza por LIB.");
        }

        if (libro.getPaginas() < 0) {
            incidencias.add("Numero de paginas negativo.");
        }

        return incidencias;
    }
}
