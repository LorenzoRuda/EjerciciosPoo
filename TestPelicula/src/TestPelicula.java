public class TestPelicula {
    public static void main(String[] args) {
        Pelicula p1=new Pelicula("Origen","Christopher Nolan",148);
        System.out.println("Datos de la pelicula");
        p1.mostrarInformacion();

        p1.setTitulo("Interestelar");
        p1.setDirector("Christopher Nolan");

        try {
            p1.setDuracionMinutos(-1);
        }catch(IllegalArgumentException e) {
            System.out.println("Error: "+e.getMessage());
        }
        p1.mostrarInformacion();

    }
}
