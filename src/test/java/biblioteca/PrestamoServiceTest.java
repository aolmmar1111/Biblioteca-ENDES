package biblioteca;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrestamoServiceTest {

    private final PrestamoService prestamoService = new PrestamoService();
    private final ValidadorPrestamo validadorPrestamo = new ValidadorPrestamo();

    @Nested
    @DisplayName("Pruebas validas")
    class PruebasValidas {

        @Test
        @DisplayName("Acepta una solicitud correcta")
        void aceptaSolicitudCorrecta() {
            SolicitudPrestamo solicitud = crearSolicitud("Ana", 25, false, "LIB123", "ADULTOS", 200);

            ResultadoPrestamo resultado = prestamoService.evaluar(solicitud);

            assertTrue(resultado.isPrestamoPermitido());
            assertEquals("Prestamo aceptado", resultado.getMensajeFinal());
        }

        @Test
        @DisplayName("No registra incidencias en una solicitud correcta")
        void solicitudCorrectaNoTieneIncidencias() {
            SolicitudPrestamo solicitud = crearSolicitud("Luis", 30, false, "LIB999", "JUVENIL", 120);

            List<String> incidencias = validadorPrestamo.validar(solicitud);

            assertTrue(incidencias.isEmpty());
        }

        @Test
        @DisplayName("Asigna el plazo normal a un libro de paginas normales")
        void asignaPlazoNormal() {
            SolicitudPrestamo solicitud = crearSolicitud("Marta", 40, false, "LIB234", "ADULTOS", 150);

            ResultadoPrestamo resultado = prestamoService.evaluar(solicitud);

            assertEquals(15, resultado.getPlazo());
        }

        @Test
        @DisplayName("Aumenta el plazo en libros de menos de 50 paginas")
        void aumentaPlazoEnLibroCorto() {
            SolicitudPrestamo solicitud = crearSolicitud("Pedro", 22, false, "LIB777", "ADULTOS", 40);

            ResultadoPrestamo resultado = prestamoService.evaluar(solicitud);

            assertEquals(25, resultado.getPlazo());
        }
    }

    @Nested
    @DisplayName("Pruebas invalidas")
    class PruebasInvalidas {

        @Test
        @DisplayName("Detecta nombre vacio")
        void detectaNombreVacio() {
            SolicitudPrestamo solicitud = crearSolicitud("", 20, false, "LIB123", "ADULTOS", 200);

            List<String> incidencias = validadorPrestamo.validar(solicitud);

            assertTrue(incidencias.contains("El nombre esta vacio."));
        }

        @Test
        @DisplayName("Detecta edad negativa")
        void detectaEdadNegativa() {
            SolicitudPrestamo solicitud = crearSolicitud("Ana", -1, false, "LIB123", "ADULTOS", 200);

            List<String> incidencias = validadorPrestamo.validar(solicitud);

            assertTrue(incidencias.contains("Edad negativa detectada."));
        }

        @Test
        @DisplayName("Detecta codigo de libro incorrecto")
        void detectaCodigoIncorrecto() {
            SolicitudPrestamo solicitud = crearSolicitud("Ana", 25, false, "ABC12", "ADULTOS", 200);

            List<String> incidencias = validadorPrestamo.validar(solicitud);

            assertTrue(incidencias.contains("El codigo no empieza por LIB."));
        }

        @Test
        @DisplayName("Rechaza usuarios sancionados")
        void rechazaUsuarioSancionado() {
            SolicitudPrestamo solicitud = crearSolicitud("Ana", 25, true, "LIB123", "ADULTOS", 200);

            ResultadoPrestamo resultado = prestamoService.evaluar(solicitud);

            assertFalse(resultado.isPrestamoPermitido());
            assertEquals("Usuario sancionado. Prestamo denegado.", resultado.getMensajeFinal());
        }
    }

    @Nested
    @DisplayName("Pruebas de valor limite")
    class PruebasValorLimite {

        @Test
        @DisplayName("Acepta edad 120 como limite superior valido")
        void aceptaEdadCientoVeinte() {
            SolicitudPrestamo solicitud = crearSolicitud("Julia", 120, false, "LIB123", "ADULTOS", 200);

            List<String> incidencias = validadorPrestamo.validar(solicitud);

            assertFalse(incidencias.contains("Edad poco realista."));
        }

        @Test
        @DisplayName("Marca edad 121 como limite superior invalido")
        void marcaEdadCientoVeintiunoComoInvalida() {
            SolicitudPrestamo solicitud = crearSolicitud("Julia", 121, false, "LIB123", "ADULTOS", 200);

            List<String> incidencias = validadorPrestamo.validar(solicitud);

            assertTrue(incidencias.contains("Edad poco realista."));
        }
    }

    @Nested
    @DisplayName("Pruebas de regresion")
    class PruebasRegresion {

        @Test
        @DisplayName("Calcula la multa multiplicando dias por multa diaria")
        void calculaMultaMultiplicandoDiasPorMultaDiaria() {
            double multa = prestamoService.calcularMulta(4);

            assertEquals(3.0, multa);
        }

        @Test
        @DisplayName("No marca como sancionado a un usuario no sancionado")
        void noMarcaComoSancionadoAUsuarioNoSancionado() {
            SolicitudPrestamo solicitud = crearSolicitud("Ana", 25, false, "LIB123", "ADULTOS", 200);

            ResultadoPrestamo resultado = prestamoService.evaluar(solicitud);

            assertTrue(resultado.isPrestamoPermitido());
        }

        @Test
        @DisplayName("Un codigo de libro demasiado corto no rompe la validacion")
        void codigoCortoNoRompeLaValidacion() {
            SolicitudPrestamo solicitud = crearSolicitud("Ana", 25, false, "LI", "ADULTOS", 200);

            List<String> incidencias = assertDoesNotThrow(() -> validadorPrestamo.validar(solicitud));

            assertTrue(incidencias.contains("Codigo de libro demasiado corto."));
        }
    }

    private SolicitudPrestamo crearSolicitud(String nombre, int edad, boolean sancionado, String codigo, String categoria, int paginas) {
        Usuario usuario = new Usuario(nombre, edad, sancionado);
        Libro libro = new Libro(codigo, categoria, paginas);

        return new SolicitudPrestamo(usuario, libro);
    }
}
