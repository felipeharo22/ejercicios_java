public class ArchivoImagen extends Archivo {
    private String resolucion;

    public ArchivoImagen(String nombre, double tamanoMB, String resolucion) {
        super(nombre, tamanoMB);
        this.resolucion = resolucion;
    }

    public double calcularEspacioProcesado() {
        return getTamanoMB() * 1.5;
    }

    public String mostrarInformacion() {
        return "Imagen: " + super.mostrarInformacion() + " - " + resolucion + " - Procesado " + calcularEspacioProcesado() + " MB";
    }
}
