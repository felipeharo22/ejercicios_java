public class Main {
    public static void main(String[] args) {
        VersionSoftware[] versiones = new VersionSoftware[5];
        versiones[0] = new VersionSoftware("1.0", "2026-01-10", true, 25);
        versiones[1] = new VersionSoftware("1.1", "2026-02-15", true, 12);
        versiones[2] = new VersionSoftware("2.0", "2026-04-01", false, 60);
        versiones[3] = new VersionSoftware("2.1", "2026-05-20", true, 18);
        versiones[4] = new VersionSoftware("3.0", "2026-08-30", false, 45);

        AnalizadorVersiones analizador = new AnalizadorVersiones(versiones);

        System.out.println("Estables: " + analizador.contarEstables());
        System.out.println("Total de cambios: " + analizador.sumarCambios());

        VersionSoftware encontrada = analizador.buscarVersion("2.1");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarInformacion());
        }
        if (analizador.buscarVersion("9.9") == null) {
            System.out.println("9.9 no existe");
        }

        VersionSoftware mayor = analizador.obtenerVersionMasCambios();
        System.out.println("Mas cambios: " + mayor.mostrarInformacion());
    }
}
