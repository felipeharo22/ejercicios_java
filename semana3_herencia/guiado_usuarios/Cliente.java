public class Cliente extends Usuario {
    private String plan;

    public Cliente(String username, String correo, String plan) {
        super(username, correo);
        this.plan = plan;
    }

    public String obtenerPermisos() {
        return "Usar el sistema y crear solicitudes";
    }

    public String mostrarInformacion() {
        return "Cliente: " + super.mostrarInformacion() + " - Plan " + plan;
    }
}
