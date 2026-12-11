public class App {
    public static void main(String[] args) throws Exception {


        Suscripcion suscripcion = new Suscripcion("Pedro", Plan.CLOUD_GAMING_PRO, 12, false);
        System.out.println(suscripcion.toString());

        Suscripcion suscripcion2 = new Suscripcion("Maria", Plan.MUSICA_DUO, 10, true);
        System.out.println(suscripcion2.toString());

        Suscripcion suscripcion3 = new Suscripcion("Juan", Plan.PASE_TODO_EN_UNO, 2, true);
        System.out.println(suscripcion3.toString());

        Suscripcion suscripcion4 = new Suscripcion("Pepe", Plan.SERIE_ANIME_PLUS, 17, false);
        System.out.println(suscripcion4.toString());

        System.out.println(Suscripcion.mostrarTarifaGrupal());
    }
}
