public class InterfacesExtendidas {
    public static void main(String[] args) {
        Cancion c1 = new Cancion();

        Reproducible r=c1;
        Grabable g=c1;
        Multimedia m=c1;

        g.grabar();
        m.grabar();
        System.out.println();
        r.reproducir();
        m.reproducir();

        Telefono telefono=new Telefono();
        telefono.conectar();

    }
}
