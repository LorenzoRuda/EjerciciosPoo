public class TestEmpleado {
    public static void main(String[] args) {
        Empleado[] empleados = {new Empleado("Julian","baños",700.25),
        new Gerente("Wilker","Nose",1254.23,0.23),
        new Desarrollador("Lorenzo","Desarrollo",800,"Java")};
        for (Empleado empleado : empleados) {
            empleado.mostrarInformacion();
            System.out.println();
        }
    }
}
