package biblioteca;

public class ResultadoPrestamo {

    private boolean prestamoPermitido;
    private String mensajeFinal;
    private double multa;
    private int plazo;
    private double descuento;
    private int prioridad;

    public ResultadoPrestamo(boolean prestamoPermitido, String mensajeFinal, double multa, int plazo, double descuento, int prioridad) {
        this.prestamoPermitido = prestamoPermitido;
        this.mensajeFinal = mensajeFinal;
        this.multa = multa;
        this.plazo = plazo;
        this.descuento = descuento;
        this.prioridad = prioridad;
    }

    public boolean isPrestamoPermitido() {
        return prestamoPermitido;
    }

    public String getMensajeFinal() {
        return mensajeFinal;
    }

    public double getMulta() {
        return multa;
    }

    public int getPlazo() {
        return plazo;
    }

    public double getDescuento() {
        return descuento;
    }

    public int getPrioridad() {
        return prioridad;
    }
}
