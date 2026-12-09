public class Avion implements Volador{
    @Override
    public void volar() {
        System.out.println("Ha despegado");
    }

    @Override
    public void aterrizar() {
        System.out.println("El avion ha llegado a su destino");
    }
}
