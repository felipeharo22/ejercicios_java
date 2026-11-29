public class NotificacionSMS extends Notificacion {
    private String telefono;

    public NotificacionSMS(String destinatario, String mensaje, String telefono) {
        super(destinatario, mensaje);
        this.telefono = telefono;
    }

    public String generarMensaje() {
        return "[SMS] Tel: " + telefono + " | " + super.generarMensaje();
    }
}
