public class Profesor {
    private String nombre;
    private double salario;
    private  String departamento;

    public Profesor(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        if(salario<0){
            throw new IllegalArgumentException("Salario no puede ser menor a 0");
        }else{
            this.salario=salario;
        }
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario<0){
            throw new IllegalArgumentException("Salario no puede ser menor a 0");
        }else{
            this.salario=salario;
        }
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "nombre='" + nombre + '\'' +
                ", salario=" + salario +
                ", departamento='" + departamento + '\'' +
                '}';
    }
    public void mostrarInformacion(){
        System.out.println(toString());
    }
}
