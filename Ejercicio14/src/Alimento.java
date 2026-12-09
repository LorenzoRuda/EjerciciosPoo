import java.time.LocalDate;

public class Alimento extends Producto{
    protected LocalDate fechaCaducidad;

    public Alimento(String nombre, double precio, int cantidad, LocalDate fechaCaducidad) {
        super(nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Fecha de caducidad: "+fechaCaducidad);
    }

}
