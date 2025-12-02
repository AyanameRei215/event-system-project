package MKR;

public class EventSystemDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація системи менеджменту подій ===\n");

        EventManager eventManager = EventManager.getInstance();

        AuthModule authModule = new AuthModule("AuthModule");
        LoggingModule loggingModule = new LoggingModule("LoggingModule");
        UserInterfaceModule uiModule = new UserInterfaceModule("UserInterface");

        System.out.println("Створено всі модулі та підписано їх на події\n");

        authModule.loginUser("user123");

        authModule.logoutUser("user123");

        loggingModule.logAccessError("Недостатньо прав для доступу до ресурсу");

        System.out.println("\n=== Системне сповіщення ===");
        eventManager.notifyAllEvents("Система буде перезавантажена через 5 хвилин");

        System.out.println("\n=== Демонстрація завершена ===");
    }
}