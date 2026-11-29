public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Administrador("admin1", "admin@demo.com", 3);
        Usuario u2 = new Desarrollador("dev1", "dev@demo.com", "Java");
        Usuario u3 = new Cliente("cliente1", "cliente@demo.com", "Premium");

        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(u1);
        sistema.agregarUsuario(u2);
        sistema.agregarUsuario(u3);

        System.out.println(sistema.mostrarUsuarios());
        System.out.println("Permisos admin1: " + u1.obtenerPermisos());
        System.out.println("Permisos dev1: " + u2.obtenerPermisos());
        System.out.println("Permisos cliente1: " + u3.obtenerPermisos());

        Usuario encontrado = sistema.buscarUsuario("dev1");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (sistema.buscarUsuario("nadie") == null) {
            System.out.println("nadie no existe");
        }

        System.out.println("Eliminar cliente1: " + sistema.eliminarUsuario("cliente1"));
        System.out.println(sistema.mostrarUsuarios());
    }
}
