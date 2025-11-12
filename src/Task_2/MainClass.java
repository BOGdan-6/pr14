package Task_2;
import Task_2.OtherClasses.User;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class MainClass {
    public static void main(String[] args) {
        /*Comparator<User> userComparator = new Comparator<>() {
            @Override
            public int compare(User user1, User user2) {
                return user1.getUserId() - user2.getUserId();
            }
        };*/

        Comparator<User> userComparator = new Comparator<>() {
            @Override
            public int compare(User user1, User user2) {
                return String.CASE_INSENSITIVE_ORDER.compare(user1.getName(), user2.getName());
            }
        };

        Map<User, String> users = new TreeMap<>(userComparator);
        fillWithData(users);

        System.out.println("Пользователи: ");
        for (Map.Entry<User, String> entry : users.entrySet()) {
            System.out.println(entry);
        }
    }

    private static void fillWithData(Map<User, String> users) {
        users.put(new User(545, "Николай"), "Россия");
        users.put(new User(8934, "Томас"), "Португалия");
        users.put(new User(45, "Ив"), "Франция");
        users.put(new User(5758, "Лили"), "Италия");
        users.put(new User(247, "Винг"), "Гонконг");
    }
}
