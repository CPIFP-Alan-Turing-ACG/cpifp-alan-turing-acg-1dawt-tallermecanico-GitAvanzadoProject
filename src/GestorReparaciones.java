public class GestorReparaciones {
    private int totalReparaciones;

    // constructor
    public GestorReparaciones(int reparaciones){
        this.totalReparaciones=reparaciones;
    }

    //get campo totalReparaciones
    public int getTotalReparaciones(){
        return totalReparaciones;
    }
    
    //get campo totalReparaciones
    public void setTotalReparaciones(int reparaciones){
        this.totalReparaciones = reparaciones;
    }

    public void procesarReparacion() {
        // TODO: Implementar lógica (Alumno B)
        System.out.println("Función no implementada aún");
    }
    public void registroAveria(){
        System.out.println("Hoy 23 de enero se ha registrado una averia de motor");
    }
}
