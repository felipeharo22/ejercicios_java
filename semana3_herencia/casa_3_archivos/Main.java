public class Main {
    public static void main(String[] args) {
        Archivo a1 = new ArchivoTexto("informe.txt", 2, 1500);
        Archivo a2 = new ArchivoTexto("notas.txt", 1, 600);
        Archivo a3 = new ArchivoImagen("logo.png", 4, "1920x1080");
        Archivo a4 = new ArchivoImagen("foto.jpg", 6, "4000x3000");
        Archivo a5 = new ArchivoVideo("demo.mp4", 120, 5);
        Archivo a6 = new ArchivoVideo("clase.mp4", 300, 20);

        RepositorioArchivos repositorio = new RepositorioArchivos();
        repositorio.agregarArchivo(a1);
        repositorio.agregarArchivo(a2);
        repositorio.agregarArchivo(a3);
        repositorio.agregarArchivo(a4);
        repositorio.agregarArchivo(a5);
        repositorio.agregarArchivo(a6);

        System.out.println(repositorio.mostrarArchivos());
        System.out.println("Espacio procesado texto: " + a1.calcularEspacioProcesado());
        System.out.println("Espacio procesado imagen: " + a3.calcularEspacioProcesado());
        System.out.println("Espacio procesado video: " + a5.calcularEspacioProcesado());
        System.out.println("Espacio total procesado: " + repositorio.calcularEspacioTotalProcesado());
    }
}
