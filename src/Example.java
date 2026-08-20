class Person {
    String name;
}

public class Example {
    public static void main(String[] args) {

        Person p1 = new Person();
        p1.name = "Alex";

        Person p2 = p1;

        p2.name = "John";

        System.out.println(p1.name);
    }
}

// p1 - локальная переменная (stack) которая ссылается на обьект,  Person - сам класс (heap), new Person() - cоздание объекта
