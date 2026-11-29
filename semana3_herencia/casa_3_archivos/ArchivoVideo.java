public class ArchivoVideo extends Archivo {
    private int duracionMinutos;

    public ArchivoVideo(String nombre, double tamanoMB, int duracionMinutos) {
        super(nombre, tamanoMB);
        this.duracionMinutos = duracionMinutos;
    }

    public double calcularEspacioProcesado() {
        return getTamanoMB() * 2;
    }

    public String mostrarInformacion() {
        return "Video: " + super.mostrarInformacion() + " - " + duracionMinutos + " min - Procesado " + calcularEspacioProcesado() + " MB";
    }
}
