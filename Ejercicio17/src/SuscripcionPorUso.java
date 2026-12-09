public class SuscripcionPorUso extends Suscripcion{
    protected double gigasConsumidos;
    protected double precioPorGiga;

    public SuscripcionPorUso(String nombreUsuario, double gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        if(gigasConsumidos < 0 || precioPorGiga < 0){
            throw new IllegalArgumentException("No pueden ser negativos los gigas");
        }else{
            this.gigasConsumidos = gigasConsumidos;
            this.precioPorGiga = precioPorGiga;
        }
    }

    @Override
    public double calcularCuotaMensual() {
        return this.gigasConsumidos*this.precioPorGiga;
    }
}
