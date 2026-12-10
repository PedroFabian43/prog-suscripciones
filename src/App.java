public class App {
    public static void main(String[] args) throws Exception {

        Suscripcion suscripcion = new Suscripcion("Pedro", Plan.CLOUD_GAMING_PRO, 12, false);
        System.out.println(suscripcion.toString());

        Suscripcion suscripcion2 = new Suscripcion("Maria", Plan.MUSICA_DUO, 10, true);
        System.out.println(suscripcion2.toString());

        System.out.println(Suscripcion.mostrarTarifaGrupal());
    }
}
