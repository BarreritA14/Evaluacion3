public class GestorEnvios {

    private Envio[] envios;
    private int contador;

    public GestorEnvios(int capacidad){
        envios = new Envio[capacidad];
        contador = 0;

    }

    public void agregarEnvio(Envio e) {
        envios[contador] = e;
        contador += + 1;
    }

    public Envio[] getEnvios(){
        return envios;
    }

    public int getcontador(){
        return contador;
    }
    
}
