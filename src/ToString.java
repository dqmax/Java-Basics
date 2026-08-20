public class ToString {
    public static void main(String[] args) {
        Person2 person = new Person2("Alex", 20);
        Person2 person2 = new Person2("Vasea", 26);
        System.out.println(person);
        System.out.println(person2);
    }
}

class Person2{
    String name;
    int age;

    Person2(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString(){
        return "Person { name='" + name + "', age=" + age + " }";
    }
}
