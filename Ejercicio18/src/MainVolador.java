public class MainVolador {
    public static void main(String[] args) {
        Volador[] voladores = {new Ave(),new Avion()};
        for (Volador v : voladores) {
            if(v instanceof Ave){
                v.despegar("aleteando");
            }
            v.volar();
            v.aterrizar();
            int altura=Volador.ALTURA_MAXIMA_METROS;
            System.out.println("Altura maxima a la que pueden volar: "+altura);
            System.out.println();
        }
        Volador.descripcion();

    }
}
