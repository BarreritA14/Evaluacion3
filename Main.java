public class Main {
    public static void main(String[] args) {
        
        Envio envio1 = new Envio("12345667", "bogota", 15000);
        EnvioLocal envioLocal = new EnvioLocal("12342234", "Cali", 24000, 1300);
        EnvioInternacional envioInternacional = new EnvioInternacional("23454321", "Suiza", 200000, 20000);
        Envio envio2 = new Envio("123458767", "Armenia", 159000);

        System.out.println(envio1.obtenerDetalles());
        System.out.println(envioLocal.obtenerDetalles());
        System.out.println(envioInternacional.obtenerDetalles());
        System.out.println(envio2.obtenerDetalles());


        System.out.println("-----------------------------------------------------------------");

        GestorEnvios gestorEnvios = new GestorEnvios(4);

        EnvioLocal e1 = new EnvioLocal("12334", "SOHACHA", 25000, 5000);
        EnvioLocal e2 = new EnvioLocal("12224", "Bogota", 25000, 5000);

        EnvioInternacional e3 = new EnvioInternacional("12312334", "EE.UU", 280000, 50000);
        EnvioInternacional e4 = new EnvioInternacional("12399834", "ESPAÑA", 500000, 90000);



        gestorEnvios.agregarEnvio(e1);
        gestorEnvios.agregarEnvio(e2);
        gestorEnvios.agregarEnvio(e3);
        gestorEnvios.agregarEnvio(e4);
        

        double sumaBase = 0;
        double sumaTotal = 0;
        for (int i = 0; i < gestorEnvios.getcontador(); i++){
            Envio e = gestorEnvios.getEnvios()[i];
            System.out.println(e.obtenerDetalles());
            sumaBase+= e.getCostoBase();
            sumaTotal+=e.getcostoTotal();
        }

        System.out.println("suma:" + sumaBase);
        System.out.println( "suma con gafas " + sumaTotal);
        

    }
}