public class EnvioInternacional extends Envio{

    private double impuestoAduana;

    public EnvioInternacional(String codigo, String destinatario, double costoBase,double impuestoAduana){
        super(codigo, destinatario, costoBase);
        this.impuestoAduana = impuestoAduana;
    }

    @Override
     public double getcostoTotal(){
        return getcostoTotal() + impuestoAduana;
    }

    @Override
    public String obtenerDetalles(){
        

        return obtenerDetalles() + impuestoAduana;

    }
    
}
