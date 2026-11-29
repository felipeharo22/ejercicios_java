public class Main {
    public static void main(String[] args) {
        Notificacion n1 = new NotificacionEmail("ana@demo.com", "Tu pedido fue enviado", "Pedido");
        Notificacion n2 = new NotificacionSMS("Luis", "Tu codigo es 4521", "0991234567");
        Notificacion n3 = new NotificacionPush("Marta", "Nueva version disponible", "MiApp");

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarNotificacion(n1);
        gestor.agregarNotificacion(n2);
        gestor.agregarNotificacion(n3);

        System.out.println("Email: " + n1.generarMensaje());
        System.out.println("SMS: " + n2.generarMensaje());
        System.out.println("Push: " + n3.generarMensaje());
        System.out.println();
        System.out.println(gestor.mostrarNotificaciones());
    }
}
