public class AppEvaluacionEdaU3 {
    public static void main(String[] args) {
        LoteProducto[] catalogo = {
            new LoteProducto(420, "Cacao Fino", 35),
            new LoteProducto(115, "Cafe Arabe", 50),
            new LoteProducto(780, "Camaron Entero", 20),
            new LoteProducto(230, "Atun Lomo", 40),
            new LoteProducto(510, "Banano Export", 80),
            new LoteProducto(105, "Maiz Duro", 65),
            new LoteProducto(360, "Yuca Fresca", 25)
        };

        OrganizadorCatalogo organizador = new OrganizadorCatalogo();
        organizador.ordenarPorCodigo(catalogo);

        System.out.println("Catalogo procesado:");
        for (LoteProducto lote : catalogo) {
            System.out.println(lote);
        }

        int codigoExistente = 360;
        int posExistente = organizador.buscarPorCodigoBinaria(catalogo, codigoExistente);
        System.out.println("Busqueda codigo " + codigoExistente + ": indice " + posExistente);

        int codigoAusente = 999;
        int posAusente = organizador.buscarPorCodigoBinaria(catalogo, codigoAusente);
        System.out.println("Busqueda codigo " + codigoAusente + ": indice " + posAusente);
    }
}
