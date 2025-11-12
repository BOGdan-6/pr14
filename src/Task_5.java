import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task_5 {
    private static List<User> users = new ArrayList<>();

    public static void main(String[] args) {
        // создадим 1 миллион пользователей
        for (long i = 1; i <= 1_000_000L; i++) {
            users.add(new User(i, "Имя " + i));
        }

        final long startTime = System.nanoTime();
        User user = findUser(378_366L);
        final long endTime = System.nanoTime();

        System.out.println("Найден пользователь: " + user);
        System.out.println("Поиск занял " + (endTime - startTime) + " наносекунд.");
    }

    private static User findUser(Long userId) {
        //Оказывается сортировка элементов очень затрытный процесс
        //Collections.sort(users);

        // Если id идут строго по порядку от 1 до 1_000_000 то операция выполняется за константное время
        int index = (int) (userId - 1);// -1 потому что у нас заполнение идёт с 1

        if (index >= 0 && index < users.size() && users.get(index).id.equals(userId)) {
            return users.get(index);
        }
        return null;
    }

    static class User implements Comparable<User> {
        Long id;
        String name;

        public User(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "User{id=" + id + ", name='" + name + "'}";
        }

        @Override
        public int compareTo(User element) {
            return Long.compare(this.id, element.id);
        }
    }
}
