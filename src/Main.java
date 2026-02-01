public class Main {
    public static void main(String[] args) {
        System.out.println("Sistema de Gestión de Taller FastFix v1.0");
        System.out.println("-----------------------------------------");

        // TODO: Alumno A debe inicializar aquí el gestor de vehículos
        GestorVehiculos Vehiculos = new GestorVehiculos();
        Vehiculos.registrarVehiculo();

        
        // TODO: Alumno C debe inicializar aquí el inventario
        Inventario inv = new Inventario();
        inv.comprobarStock();
        inv.diarevisarStock();

        // TODO: Alumno B debe registrar una reparación de prueba
        
        System.out.println("Sistema detenido.");
    }
}
