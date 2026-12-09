public interface Volador {
    public static final int ALTURA_MAXIMA_METROS=1200;
    void volar();
    public default void aterrizar(){
        System.out.println("Ha aterrizado");
    }
    private void anunciar(String mensaje){
        System.out.println(mensaje);
    }
    public default void despegar(String mensaje){
        anunciar(mensaje);
    }
    public static void descripcion(){
        System.out.println("objeto o animal capaz de volar");
    }
}
