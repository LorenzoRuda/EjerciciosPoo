public class Ave implements Volador{
    @Override
    public void volar(){
        System.out.println("Uuuuuu");
    }

    @Override
    public void aterrizar() {
        Volador.super.aterrizar();
    }
}
