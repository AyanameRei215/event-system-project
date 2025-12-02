package MKR;

public class AuthModule implements EventListener {
    private String name;

    public AuthModule(String name) {
        this.name = name;
        EventManager.getInstance().subscribe("user_login", this);
        EventManager.getInstance().subscribe("user_logout", this);
    }

    @Override
    public void update(String eventType, String message) {
        switch (eventType) {
            case "user_login":
                System.out.println(name + ": Користувач авторизувався");
                break;
            case "user_logout":
                System.out.println(name + ": Користувач вийшов з системи");
                break;
            case "ALL":
                System.out.println(name + ": Системне сповіщення: " + message);
                break;
        }
    }

    public void loginUser(String username) {
        System.out.println("\n=== Авторизація користувача " + username + " ===");
        EventManager.getInstance().notify("user_login", "Користувач " + username + " увійшов у систему");
    }

    public void logoutUser(String username) {
        System.out.println("\n=== Вихід користувача " + username + " ===");
        EventManager.getInstance().notify("user_logout", "Користувач " + username + " вийшов з системи");
    }
}