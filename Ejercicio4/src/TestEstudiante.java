public class TestEstudiante {
    public static void main(String[] args) {
        Estudiante e1= new Estudiante("tt",18,0.0);
        Estudiante e2= new Estudiante("to",18,10.0);
        Estudiante e3= new Estudiante("uu",19,-1);
        Estudiante e4= new Estudiante("tt",18,10.5);
        int total=Estudiante.getTotalEstudiantes();
        System.out.println("Total de Estudiantes: "+total);
    }
}
