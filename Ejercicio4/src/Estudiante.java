public class Estudiante {
    private String nombre;
    private int edad;
    private double nota;
    private static int totalEstudiantes = 0;

    public Estudiante(String nombre, int edad, double nota) {
        this.nombre = nombre;
        if(edad<0){
            throw  new IllegalArgumentException("La edad no puede ser negativa");
        }else{
            this.edad = edad;
        }

        if(nota>=0 && nota<=10){
            this.nota = nota;
        }else{
            throw new IllegalArgumentException("La nota no puede ser mayor entre 0 e 10");
        }
        totalEstudiantes++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }
    public void mostrarInformacion(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", nota=" + nota +
                '}';
    }
    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }
}
