public abstract class CreadorNotificacion {
    public abstract Notificacion crearNotificacion(); //Metodo fábrica: Las subclases deciden qué notificador instanciar
    public void procesarEnvio(String mensaje){
        Notificacion noti = crearNotificacion(); //Pide el objeto a la fábrica correspondiente
        System.out.println("Preparando plataforma y validando destinatario...");
        noti.enviar(mensaje); //Usa la notificación de forma genérica
    }
}