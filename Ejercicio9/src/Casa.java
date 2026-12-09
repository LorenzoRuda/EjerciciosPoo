public class Casa {
    private String direccion;

    public Casa(String direccion) {
        this.direccion = direccion;
    }
    public class Habitacion {
        private String nombre;

        public Habitacion(String nombre) {
            this.nombre = nombre;
        }
        public void imprimir(){
            System.out.println("Direccion: "+direccion+"\n"+
                    "Habitacion: "+nombre);
        }
    }
    public static class Contructora{
        private String nombre;

        public Contructora(String nombre) {
            this.nombre = nombre;
        }
        public void imprimir(){
            System.out.println("Constructora: "+nombre);
        }
    }
}
