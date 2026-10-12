public class Main {
    public static void main(String[] args){
        //Obtenemos el controlador (única instancia)
        ControladorHardware robot1 = ControladorHardware.getControladorHardware();
        //Verificamos la disponibilidad y enviamos un comando
        if(robot1.validarDisponibilidad()){
            robot1.enviarComando("Mover_Brazo_Derecho");
        }
        System.out.println("Estado actual del robot: " +robot1.consultarEstado());
        //Intentamos obtener el controlador otra vez
        ControladorHardware robot2 = ControladorHardware.getControladorHardware();
        robot2.enviarComando("Mover_Brazo_Izquierdo");
        System.out.println("Estado actual del robot: " +robot2.consultarEstado());
        //Prueba del Patrón Singleton
        System.out.println("\nVerificando restricción arquitectónica.");
        System.out.println("¿robot1 y robot2 son exactamente la misma referencia?: " +(robot1 == robot2));//Imprime: true (o imprime false si no hay solo una instancia, y no cumple con el patrón)
    }
}
