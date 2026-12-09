public class Prueba {
    public static void main(String[] args) {
        Profesor p=new Profesor("Javier",1500.50,"DAM");
        p.mostrarInformacion();
        p.setSalario(0);
        p.mostrarInformacion();
        p.setSalario(-1);
        p.mostrarInformacion();
    }
}
