public class Gerente extends Empleado{
    private double bono;

    public Gerente(String nombre, String departamento, double salario, double bono) {
        super(nombre, departamento, salario);
        this.bono = bono;
    }

    public double getBono() {
        return bono;
    }

    public void setBono(double bono) {
        this.bono = bono;
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "bono=" + bono +
                "nombre" + super.getNombre() +
                ", departamento" + super.getDepartamento() +
                ", salario=" + super.getSalario() +
                '}';
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("bono: " + bono);
    }
}
