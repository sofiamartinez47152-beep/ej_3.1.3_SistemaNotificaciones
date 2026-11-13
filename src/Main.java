public class Main {
    public static void main(String[] args) {
        System.out.println("Probando Notificación por Email:");
        CreadorNotificacion gestorEmail = new CreadorEmail(); //Usa la fábrica de Email
        gestorEmail.procesarEnvio("¡Hola! Tu pedido ha sido confirmado.");

        System.out.println("\nProbando Notificación por SMS:");
        CreadorNotificacion gestorSMS = new CreadorSMS(); //Usa la fábrica de SMS
        gestorSMS.procesarEnvio("Tu código de verificación es 4589.");
    }
}