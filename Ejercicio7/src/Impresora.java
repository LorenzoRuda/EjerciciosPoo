public class Impresora {
    public void imprimir(int a){
        System.out.println(a);
    }
    public void imprimir(double a){
        System.out.println(a);
    }
    public void imprimir(String texto){
        System.out.println(texto);
    }
    public void imprimir(String texto, int veces){
        for(int i = 1; i <= veces; i++){
            System.out.println(texto);
        }
    }
    public String imprimir(int a){
        String texto = String.valueOf(a);
        return texto;
    }
}
