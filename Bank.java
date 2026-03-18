import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, User> users;

    public Bank() {
        users = new HashMap<>();
        // Pre-loaded demo users
        addUser(new User("admin", "1234", 5000.00));
        addUser(new User("user1", "4321", 1200.50));
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    public User authenticate(String id, String pin) {
        User user = users.get(id);
        if (user != null && user.getUserPin().equals(pin)) {
            return user;
        }
        return null;
    }

    public User getUser(String id) {
        return users.get(id);
    }
}
