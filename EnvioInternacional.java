public class EnvioInternacional extends Envio{

    private double impuestoAduana;

    public EnvioInternacional(String codigo, String destinatario, double costoBase,double impuestoAduana){
        super(codigo, destinatario, costoBase);
        this.impuestoAduana = impuestoAduana;
    }

    @Override
     public double getcostoTotal(){
        return getCostoBase() + impuestoAduana;
    }

    @Override
    public String obtenerDetalles(){
        

        return super.obtenerDetalles() + impuestoAduana;

    }
    
}
