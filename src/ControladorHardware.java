public class ControladorHardware {
    //Atributo estático privado que almacena la única instancia
    private static ControladorHardware instanciaUnica;
    //Atributos para el estado interno del dispositivo robótico
    private boolean disponible;
    private String estadoActual;
    //Constructor privado para evitar que usen 'new ControladorHardware()' afuera
    private ControladorHardware(){
        this.disponible = true;
        this.estadoActual = "En espera / listo";
        System.out.println("\n¡Puerto físico inicializado y conectado al dispositivo robótico!");
    }
    //Metodo estático de acceso público
    public static ControladorHardware getControladorHardware(){
        //Si la instancia es nula, quiere decir que nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new ControladorHardware();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo para enviar comandos al dispositivo
    public void enviarComando(String comando){
        //Condición para saber si el robot está libre o ocupado
        if(disponible){
            System.out.println("Enviando comando al robot: [" +comando+ "]");
            this.estadoActual = "Ejecutando: " +comando; //Actualiza el estado del robot
        }else{
            System.out.println("ERROR: El dispositivo está ocupado. No se pudo enviar: " +comando); //Se imprime en caso de que no esté disponible
        }
    }
    //Metodo para consultar su estado operacional actual
    public String consultarEstado(){
        return this.estadoActual;
    }
    //Metodo que permite validar si el dispositivo se encuentra disponible
    public boolean validarDisponibilidad(){
        return this.disponible;
    }
}
