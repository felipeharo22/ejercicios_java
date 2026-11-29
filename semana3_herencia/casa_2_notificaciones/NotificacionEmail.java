public class NotificacionEmail extends Notificacion {
    private String asunto;

    public NotificacionEmail(String destinatario, String mensaje, String asunto) {
        super(destinatario, mensaje);
        this.asunto = asunto;
    }

    public String generarMensaje() {
        return "[EMAIL] Asunto: " + asunto + " | " + super.generarMensaje();
    }
}
