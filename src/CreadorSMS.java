public class CreadorSMS extends CreadorNotificacion {
    @Override
    public Notificacion crearNotificacion(){
        return new NotificacionSMS(); //Fábrica especializada en crear notificador de SMS
    }
}