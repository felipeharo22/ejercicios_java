import java.util.ArrayList;

public class RepositorioArchivos {
    private ArrayList<Archivo> archivos;

    public RepositorioArchivos() {
        archivos = new ArrayList<>();
    }

    public void agregarArchivo(Archivo archivo) {
        archivos.add(archivo);
    }

    public double calcularEspacioTotalProcesado() {
        double total = 0;
        for (Archivo a : archivos) {
            total += a.calcularEspacioProcesado();
        }
        return total;
    }

    public String mostrarArchivos() {
        String resultado = "";
        for (Archivo a : archivos) {
            resultado += a.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
