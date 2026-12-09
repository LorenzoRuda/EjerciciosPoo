public class TestImpresora {
    public static void main(String[] args) {
        Impresora impresora1 = new Impresora();
        impresora1.imprimir("Impresora 1", 10);
        impresora1.imprimir(5);
        String texto = impresora1.impresora(5);
        System.out.println(texto);
    }
}
