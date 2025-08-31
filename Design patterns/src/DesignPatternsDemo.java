import java.util.ArrayList;
import java.util.List;

class NotificationManager {
    private static NotificationManager instance;
    private List<Observer> observers = new ArrayList<>();
    
    private NotificationManager() {}
    
    public static NotificationManager getInstance() {
        if (instance == null) {
            instance = new NotificationManager();
        }
        return instance;
    }
    
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}

interface Observer {
    void update(String message);
}

class User implements Observer {
    private String name;
    
    public User(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String message) {
        System.out.println(name + " recebeu a notificação: " + message);
    }
}

interface NotificationStrategy {
    void send(String message);
}

class EmailNotification implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println("Enviando notificação por EMAIL: " + message);
    }
}

class SMSNotification implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println("Enviando notificação por SMS: " + message);
    }
}

class PushNotification implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println("Enviando notificação por PUSH: " + message);
    }
}

class NotificationService {
    private NotificationStrategy strategy;
    
    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void sendNotification(String message) {
        if (strategy != null) {
            strategy.send(message);
        }
    }
}

public class DesignPatternsDemo {
    public static void main(String[] args) {
        NotificationManager manager = NotificationManager.getInstance();
        
        User user1 = new User("João Silva");
        User user2 = new User("Maria Santos");
        User user3 = new User("Pedro Alves");
        
        manager.addObserver(user1);
        manager.addObserver(user2);
        manager.addObserver(user3);
        
        NotificationService notificationService = new NotificationService();
        
        System.out.println("=== NOTIFICAÇÕES ===");
        
        notificationService.setStrategy(new EmailNotification());
        notificationService.sendNotification("Promoção especial de verão!");
        manager.notifyObservers("Promoção especial de verão!");
        
        System.out.println("---------------------");
        
        notificationService.setStrategy(new SMSNotification());
        notificationService.sendNotification("Sua encomenda foi entregue.");
        manager.notifyObservers("Sua encomenda foi entregue.");
        
        System.out.println("---------------------");
        
        notificationService.setStrategy(new PushNotification());
        notificationService.sendNotification("Você tem uma nova mensagem.");
        manager.notifyObservers("Você tem uma nova mensagem.");
        
        System.out.println("---------------------");
        
        manager.removeObserver(user2);
        notificationService.setStrategy(new EmailNotification());
        notificationService.sendNotification("Novos recursos disponíveis!");
        manager.notifyObservers("Novos recursos disponíveis!");
    }
}
