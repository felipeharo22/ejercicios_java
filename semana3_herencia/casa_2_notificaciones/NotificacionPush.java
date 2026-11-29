public class NotificacionPush extends Notificacion {
    private String aplicacion;

    public NotificacionPush(String destinatario, String mensaje, String aplicacion) {
        super(destinatario, mensaje);
        this.aplicacion = aplicacion;
    }

    public String generarMensaje() {
        return "[PUSH] App: " + aplicacion + " | " + super.generarMensaje();
    }
}
