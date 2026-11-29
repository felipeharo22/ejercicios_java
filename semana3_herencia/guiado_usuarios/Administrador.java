public class Administrador extends Usuario {
    private int nivelAdministracion;

    public Administrador(String username, String correo, int nivelAdministracion) {
        super(username, correo);
        this.nivelAdministracion = nivelAdministracion;
    }

    public String obtenerPermisos() {
        return "Gestionar usuarios y configuracion";
    }

    public String mostrarInformacion() {
        return "Administrador: " + super.mostrarInformacion() + " - Nivel " + nivelAdministracion;
    }
}
