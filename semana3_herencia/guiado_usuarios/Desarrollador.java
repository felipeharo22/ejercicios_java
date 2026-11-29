public class Desarrollador extends Usuario {
    private String lenguaje;

    public Desarrollador(String username, String correo, String lenguaje) {
        super(username, correo);
        this.lenguaje = lenguaje;
    }

    public String obtenerPermisos() {
        return "Editar codigo y publicar versiones";
    }

    public String mostrarInformacion() {
        return "Desarrollador: " + super.mostrarInformacion() + " - " + lenguaje;
    }
}
