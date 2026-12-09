public class MainComposicion {
    public static void main(String[] args) {
        Procesador p=new Procesador(2);
        Ordenador o1=new Ordenador("Marca","Modelo",p.getNucleos());
        Ordenador o2=new Ordenador();
        Ordenador o3=new Ordenador("HP","No se");
        System.out.println(o1);
        System.out.println();
        System.out.println(o2);
        System.out.println();
        System.out.println(o3);
    }
}
