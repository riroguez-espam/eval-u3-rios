public class LoteProducto implements Comparable<LoteProducto> {
    private final int codigo;
    private final String nombre;
    private final int stock;

    public LoteProducto(int codigo, String nombre, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public int compareTo(LoteProducto otro) {
        return Integer.compare(this.codigo, otro.codigo);
    }

    @Override
    public String toString() {
        return "Lote{codigo=" + codigo + ", nombre='" + nombre + "', stock=" + stock + "}";
    }
}
