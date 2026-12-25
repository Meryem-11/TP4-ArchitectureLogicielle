public abstract class DecorateurNotification
        implements Notification {

    protected Notification notification;

    public DecorateurNotification(Notification notification) {
        this.notification = notification;
    }
}