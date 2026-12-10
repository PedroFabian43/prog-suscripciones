public class Suscripcion {
    public static final String TICKET = """
                                        TICKET DE SUSCRIPCIÓN
                                        ==============================
                                        Usuario: %s
                                        Plan: %S (Antigüedad: %d meses)
                                        Extra 4K/Sin anuncios: %s
                                        Total: %.2f€/Mes
                                        """;

    public static final String MSG_GASTO_GRUPAL = "Gasto grupal: %.2f€/Mes";

    public static final String MSG_EXTRA= "Activado";                       
    public static final String MSG_NO_EXTRA= "Desactivado";

    public static final double DESCUENTO= 0.15;
    public static final double TARIFA_EXTRAS = 4.50;

    public static final int MESES_FIDELIDAD = 12;
    public static final double PRECIO_MUSICA = 10;
    public static final double PRECIO_ANIME = 11;
    public static final double PRECIO_RESTO = 15;


    
    
    private static double gastoTotal;

    private String nombre;
    private Plan plan;
    private int permanencia;
    private boolean extras;

    public Suscripcion(String nombre, Plan plan, int permanencia, boolean extras){
        this.nombre = nombre;
        this.plan = plan;
        this.permanencia = permanencia;
        this.extras = extras;
    }

    public double caclcularCuota(){
        double tarifa = 0;

        switch (plan){
            case MUSICA_DUO -> tarifa = PRECIO_MUSICA;
            case SERIE_ANIME_PLUS -> tarifa = PRECIO_ANIME;
            default -> tarifa = PRECIO_RESTO;
        }

        if(permanencia >= MESES_FIDELIDAD){
            tarifa -= (tarifa * DESCUENTO);
        }

        tarifa = extras?tarifa + TARIFA_EXTRAS:tarifa;
        gastoTotal += tarifa;

        return tarifa;
    }

    public String toString(){
        return String.format(TICKET, nombre, plan, permanencia, extras?MSG_EXTRA:MSG_NO_EXTRA, caclcularCuota());
    }

    public static String mostrarTarifaGrupal(){

        return String.format(MSG_GASTO_GRUPAL, gastoTotal);
    }
}
