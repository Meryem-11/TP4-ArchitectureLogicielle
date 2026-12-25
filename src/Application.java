public class Application {

    public static void main(String[] args) {

        // 1. Creation de la notification de base
        Notification notification = new EmailNotification();

        // 2. Ajouter le chiffrement
        notification = new ChiffrementNotification(
                notification,
                new Base64Chiffreur()
        );

        // 3. Ajouter le mecanisme Retry
        notification = new RetryNotification(
                notification,
                3
        );

        // 4. Envoyer la notification
        System.out.println("Canal : " + notification.getCanal());

        boolean resultat = notification.envoyer(
                "Bonjour  !",
                "meryembahoum@gmail.com"
        );

        System.out.println("Resultat final : " + resultat);
    }
}