public class NotificacionEmail implements Notificacion {
    @Override
    public void enviar(String mensaje){
        System.out.println("Enviando Correo Electrónico con el mensaje: " + mensaje);
    }
}