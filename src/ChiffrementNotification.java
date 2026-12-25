public class ChiffrementNotification
        extends DecorateurNotification {

    private Chiffreur chiffreur;

    public ChiffrementNotification(
            Notification notification,
            Chiffreur chiffreur) {

        super(notification);
        this.chiffreur = chiffreur;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {

        System.out.println("[CHIFFREMENT] Chiffrement du message...");

        String messageChiffre = chiffreur.chiffrer(message);

        return notification.envoyer(messageChiffre, destinataire);
    }

    @Override
    public String getCanal() {
        return notification.getCanal();
    }
}