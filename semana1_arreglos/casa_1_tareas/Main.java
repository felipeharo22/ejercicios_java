public class Main {
    public static void main(String[] args) {
        Tarea[] tareas = new Tarea[6];
        tareas[0] = new Tarea("T01", "Disenar base de datos", 8, true);
        tareas[1] = new Tarea("T02", "Crear login", 5, true);
        tareas[2] = new Tarea("T03", "Pantalla de inicio", 6, false);
        tareas[3] = new Tarea("T04", "API de productos", 12, false);
        tareas[4] = new Tarea("T05", "Pruebas unitarias", 4, true);
        tareas[5] = new Tarea("T06", "Documentacion", 3, false);

        AnalizadorTareas analizador = new AnalizadorTareas(tareas);

        System.out.println("Completadas: " + analizador.contarCompletadas());
        System.out.println("Horas totales: " + analizador.calcularHorasTotales());

        Tarea encontrada = analizador.buscarPorCodigo("T03");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarInformacion());
        }
        if (analizador.buscarPorCodigo("T99") == null) {
            System.out.println("T99 no existe");
        }

        Tarea mayor = analizador.obtenerTareaMayorDuracion();
        System.out.println("Mayor duracion: " + mayor.mostrarInformacion());
    }
}
