package MKR;

public class LoggingModule implements EventListener {
    private String name;

    public LoggingModule(String name) {
        this.name = name;
        EventManager eventManager = EventManager.getInstance();
        eventManager.subscribe("user_login", this);
        eventManager.subscribe("user_logout", this);
        eventManager.subscribe("access_error", this);
        eventManager.subscribe("system_error", this);
    }

    @Override
    public void update(String eventType, String message) {
        String logMessage = String.format("[ЛОГ] %s: Подія '%s' - %s",
                name, eventType, message);
        System.out.println(logMessage);
    }

    public void logAccessError(String errorDetails) {
        System.out.println("\n=== Реєстрація помилки доступу ===");
        EventManager.getInstance().notify("access_error",
                "Помилка доступу: " + errorDetails);
    }
}