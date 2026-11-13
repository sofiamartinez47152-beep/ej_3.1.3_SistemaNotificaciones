public class CreadorEmail extends CreadorNotificacion {
    @Override
    public Notificacion crearNotificacion(){
        return new NotificacionEmail(); //Fábrica especializada en crear notificador de Email
    }
}