public class Procesador {
    private int nucleos;

    public Procesador(int nucleos) {
        if(nucleos <=0){
            throw new IllegalArgumentException("Debe de ser mayor de  0");
        }else{
            this.nucleos = nucleos;
        }
    }

    public int getNucleos() {
        return nucleos;
    }

    public void setNucleos(int nucleos) {
        this.nucleos = nucleos;
    }

    @Override
    public String toString() {
        return "Procesador{" +
                "nucleos=" + nucleos +
                '}';
    }
}
