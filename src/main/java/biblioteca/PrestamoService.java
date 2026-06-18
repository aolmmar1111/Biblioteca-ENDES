package biblioteca;

public class PrestamoService {

    public static final double MULTA_DIARIA = 0.75;
    public static final int MAX_DIAS_PRESTAMO_NORMAL = 15;

    public ResultadoPrestamo evaluar(SolicitudPrestamo solicitud) {
        Usuario usuario = solicitud.getUsuario();
        Libro libro = solicitud.getLibro();

        boolean prestamoPermitido = true;
        String mensajeFinal = "Prestamo aceptado";
        double multa = 0;
        int plazo = calcularPlazo(libro);
        double descuento = 0;
        int prioridad = 1;

        if (usuario.getEdad() < 12 && libro.getCategoria().equals("ADULTOS")) {
            mensajeFinal = "Menor con libro para adultos. Revisar manualmente.";
        }

        if (usuario.getEdad() >= 12 && libro.getCategoria().equals("INFANTIL")) {
            prestamoPermitido = false;
            mensajeFinal = "Usuario demasiado mayor para libros infantiles.";
        }

        if (usuario.isSancionado()) {
            prestamoPermitido = false;
            mensajeFinal = "Usuario sancionado. Prestamo denegado.";
        }

        return new ResultadoPrestamo(prestamoPermitido, mensajeFinal, multa, plazo, descuento, prioridad);
    }

    public double calcularMulta(int diasRetraso) {
        if (diasRetraso <= 0) {
            return 0;
        }

        return diasRetraso * MULTA_DIARIA;
    }

    private int calcularPlazo(Libro libro) {
        int plazo = MAX_DIAS_PRESTAMO_NORMAL;

        if (libro.getPaginas() < 50) {
            plazo = plazo + 10;
        }

        return plazo;
    }
}
