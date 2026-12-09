public class SuscripcionFija extends Suscripcion {
    protected double cuotaMensual;

    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        if(cuotaMensual < 0){
            throw new IllegalArgumentException("Cuota mensual negativo");
        }else{
            this.cuotaMensual = cuotaMensual;
        }
    }

    @Override
    public double calcularCuotaMensual() {
        return this.cuotaMensual;
    }
}
