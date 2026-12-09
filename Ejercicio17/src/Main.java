public class Main {
    public static void main(String[] args) {
        Suscripcion[] suscripciones = {new SuscripcionFija("Alberto",33.99),
        new SuscripcionFija("Ana",33.99),
        new SuscripcionPorUso("Ricardo",20,10.99)};

        double total=0;
        for (Suscripcion s : suscripciones){
            System.out.println(s.calcularCuotaMensual());
            total=total+s.calcularCuotaMensual();
        }
        System.out.println(total);
    }
}
