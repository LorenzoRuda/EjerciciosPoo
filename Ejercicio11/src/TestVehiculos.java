public class TestVehiculos {
    public static void main(String[] args) {
        Vehiculo[] vehiculos= {new Coche("Mercedes","nose",2024,4),
        new Moto("yamaha","nose",2026,5)};
        for (Vehiculo v: vehiculos){
            v.mostrarInformacion();
            /*if(v instanceof Moto || v instanceof Coche ){
                System.out.println();
            }*/
            System.out.println(v.descripcionCorta());
        }
    }
}
