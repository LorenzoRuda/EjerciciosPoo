public class Desarrollador extends Empleado{
    private String lenguajeDeProgramacion;

    public Desarrollador(String nombre, String departamento, double salario, String lenguajeDeProgramacion) {
        super(nombre, departamento, salario);
        this.lenguajeDeProgramacion = lenguajeDeProgramacion;
    }

    public String getLenguajeDeProgramacion() {
        return lenguajeDeProgramacion;
    }

    public void setLenguajeDeProgramacion(String lenguajeDeProgramacion) {
        this.lenguajeDeProgramacion = lenguajeDeProgramacion;
    }

    @Override
    public String toString() {
        return "Desarrollador{" +
                "lenguajeDeProgramacion='" + lenguajeDeProgramacion + '\'' +
                "nombre" + super.getNombre() +
                ", departamento" + super.getDepartamento() +
                ", salario=" + super.getSalario() +
                '}';
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("lenguajeDeProgramacion: " + lenguajeDeProgramacion);
    }
}
