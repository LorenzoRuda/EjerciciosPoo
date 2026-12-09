public class Electronico extends Producto{
    protected int garantia;

    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
            if(garantia < 0){
                throw new IllegalArgumentException("Meses negativo");
            }else {
                this.garantia = garantia;
            }
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    @Override
    public String toString() {
        return "Electronico{" +
                "garantia=" + garantia +
                '}';
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("garantia de "+garantia+" mes/meses");
    }
}
