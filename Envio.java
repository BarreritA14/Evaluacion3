public class Envio {

    private String codigo;
    private String destinatario;
    private double costoBase;

    public Envio(String codigo, String destinatario, double costoBase){
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.costoBase = costoBase;
    }

    public String obtenerDetalles(){
        String mensajef = "El codigo es: " + codigo + "El destinatario es: " + destinatario + "El costo base es: " + costoBase;

        return mensajef;
    }

    public double getcostoTotal(){
        return getcostoTotal();
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public double getCostoBase() {
        return costoBase;
    }
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    
}
