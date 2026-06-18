package biblioteca;

public class Libro {

    private String codigo;
    private String categoria;
    private int paginas;

    public Libro(String codigo, String categoria, int paginas) {
        this.codigo = codigo;
        this.categoria = categoria;
        this.paginas = paginas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getPaginas() {
        return paginas;
    }
}
