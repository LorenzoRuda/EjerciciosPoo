public class TetsLibro {
    public static void main(String[] args) {
        Libro l1=new Libro("No se","Menos",2026);
        System.out.println(l1);
        Libro l2=new Libro("No se","Menos",2026);
        System.out.println(l2);
        Libro l3=new Libro("No che","Menos",2026);
        System.out.println(l2);
        //El == compara posiciones de memoria
        System.out.println("libro 1 == libro 2 "+(l1 == l2));
        // El equals compara campo por campo
        System.out.println("libro 1 equals libro 2 "+(l1.equals(l2)));
        System.out.println("Libro 1 equals libro 3 "+(l1.equals(l3)));
        System.out.println("libro 1 equals "+l1.equals("texto"));
        System.out.println("libro 1 equals libro 1 "+l1.equals(l1));
        System.out.println("Libro 1 Hashcode: "+l1.hashCode());
        System.out.println("Libro 2 Hashcode: "+l2.hashCode());
        System.out.println("Libro 3 Hashcode: "+l3.hashCode());
    }
}
