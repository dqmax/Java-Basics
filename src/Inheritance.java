public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println(cat.isAnimal);
        System.out.println(dog.isAnimal);
        System.out.println(cat.lives);
        System.out.println(dog.lives);
        cat.walk();
        dog.walk();
    }
}

class Animal {
    boolean isAnimal;
    int lives;

    Animal(){
        isAnimal = true;
        lives = 0;
    }

    void eat(){
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    int lives = 1;

    void walk(){
        System.out.println("Dog is walking");
    }
}

class Cat extends Animal {
    int lives = 9;

    void walk(){
        System.out.println("Cat is walking");
    }
}
