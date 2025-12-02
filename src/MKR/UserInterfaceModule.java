package MKR;

public class UserInterfaceModule implements EventListener {
    private String name;

    public UserInterfaceModule(String name) {
        this.name = name;
        EventManager eventManager = EventManager.getInstance();
        eventManager.subscribe("user_login", this);
        eventManager.subscribe("user_logout", this);
        eventManager.subscribe("access_error", this);
    }

    @Override
    public void update(String eventType, String message) {
        switch (eventType) {
            case "user_login":
                System.out.println(name + ": Ласкаво просимо! Авторизація пройшла успішно.");
                break;
            case "user_logout":
                System.out.println(name + ": До побачення! Сподіваємося ще побачитися.");
                break;
            case "access_error":
                System.out.println(name + ": Увага! Виникла помилка доступу. Зверніться до адміністратора.");
                break;
            case "ALL":
                System.out.println(name + ": Системне сповіщення: " + message);
                break;
        }
    }

    public void showNotification(String notification) {
        System.out.println(name + ": Сповіщення - " + notification);
    }
}