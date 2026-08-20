public class SuperKeyword {
    public static void main(String[] args) {
        Animal2 animal2 = new Animal2("Bob");
        Dog2 dog2 = new Dog2("Bob", "Husky");

    }
}

class Animal2 {
    String name;

    Animal2(String name) {
        this.name = name;
        System.out.println("Animal2 constructor" + name);
    }
}

class Dog2 extends Animal2 {
    String breed;

    Dog2(String name, String breed) {
        super(name); // call parent constructor
        System.out.println("Dog2 constructor " + name + " " + breed);
    }
}