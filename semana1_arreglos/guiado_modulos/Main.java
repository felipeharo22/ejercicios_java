public class Main {
    public static void main(String[] args) {
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticacion", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Facturacion", "Python", 100, true);
        modulos[3] = new Modulo("Reportes", "JavaScript", 40, false);
        modulos[4] = new Modulo("Notificaciones", "Java", 10, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println(analizador.listarModulos());
        System.out.println("Terminados: " + analizador.contarTerminados());
        System.out.println("Progreso promedio: " + analizador.calcularProgresoPromedio());

        Modulo encontrado = analizador.buscarModulo("Autenticacion");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }

        Modulo noExiste = analizador.buscarModulo("Chat");
        if (noExiste == null) {
            System.out.println("Chat no existe");
        }
    }
}
