public class Suscripcion {
    public static final String TICKET = """
                                        TICKET DE SUSCRIPCIÓN
                                        ==============================
                                        Usuario: %s
                                        Plan: %S (Antigüedad: %d meses)
                                        Extra 4K/Sin anuncios: %s
                                        Total: %d €
                                        """;

    public static final String MSG_EXTRA= "Activado";                       
    public static final String MSG_NO_EXTRA= "Desactivado";

    public static final double DESCUENTO= 0.15;
    public static final double TARIFA_EXTRAS = 4.50;

    public static final int MESES_FIDELIDAD = 12;

    
    
    private static int gastoTotal;

    private String usuario;
    private Plan plan;
    private int permanencia;
    private boolean extras;


}
