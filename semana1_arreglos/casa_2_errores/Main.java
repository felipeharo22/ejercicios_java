public class Main {
    public static void main(String[] args) {
        ErrorSoftware[] errores = new ErrorSoftware[7];
        errores[0] = new ErrorSoftware("E01", "Falla al iniciar sesion", "ALTA", false);
        errores[1] = new ErrorSoftware("E02", "Boton desalineado", "BAJA", true);
        errores[2] = new ErrorSoftware("E03", "Error al guardar pedido", "ALTA", true);
        errores[3] = new ErrorSoftware("E04", "Reporte lento", "MEDIA", false);
        errores[4] = new ErrorSoftware("E05", "Texto con falta ortografica", "BAJA", false);
        errores[5] = new ErrorSoftware("E06", "Calculo de impuesto incorrecto", "MEDIA", false);
        errores[6] = new ErrorSoftware("E07", "Pantalla se congela", "ALTA", false);

        AnalizadorErrores analizador = new AnalizadorErrores(errores);

        System.out.println("Pendientes: " + analizador.contarPendientes());
        System.out.println("Errores ALTA: " + analizador.contarPorSeveridad("ALTA"));
        System.out.println("Errores MEDIA: " + analizador.contarPorSeveridad("MEDIA"));
        System.out.println("Errores BAJA: " + analizador.contarPorSeveridad("BAJA"));
        System.out.println("Listado ALTA:");
        System.out.println(analizador.listarPorSeveridad("ALTA"));

        ErrorSoftware encontrado = analizador.buscarPorCodigo("E04");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (analizador.buscarPorCodigo("E99") == null) {
            System.out.println("E99 no existe");
        }
    }
}
