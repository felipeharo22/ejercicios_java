public class ArchivoTexto extends Archivo {
    private int cantidadPalabras;

    public ArchivoTexto(String nombre, double tamanoMB, int cantidadPalabras) {
        super(nombre, tamanoMB);
        this.cantidadPalabras = cantidadPalabras;
    }

    public double calcularEspacioProcesado() {
        return getTamanoMB() * 1.1;
    }

    public String mostrarInformacion() {
        return "Texto: " + super.mostrarInformacion() + " - " + cantidadPalabras + " palabras - Procesado " + calcularEspacioProcesado() + " MB";
    }
}
