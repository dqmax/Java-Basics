public class Constructor {
    static void main() {
        User user = new User("Alex", 30);
        User user2 = new User("Misha", 20);

        System.out.println(user.name);
        System.out.println(user.age);
        System.out.println(user2.name);
        System.out.println(user2.age);
    }
}

class User {
    String name;
    int age;

    User(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
