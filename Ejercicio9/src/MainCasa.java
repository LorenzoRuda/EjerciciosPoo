public class MainCasa {
    public static void main(String[] args) {
        Casa casa = new Casa("Calle Mayor 30");
        // al ser una clase no estatica hay que crear un objeto de la clase casa antes
        Casa.Habitacion habitacion= casa.new Habitacion("Salon");
        habitacion.imprimir();
        System.out.println();
        // al ser estatica no necesita un objeto entes
        Casa.Contructora constructora = new Casa.Contructora("Obras sur");
        constructora.imprimir();
    }
}
