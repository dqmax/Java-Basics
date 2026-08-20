public class MethodOverriding {
    public static void main(String[] args) {
        Cat3 cat = new Cat3();
        Dog3 dog = new Dog3();
        Fish fish = new Fish();

        cat.say();
        dog.say();
        fish.say();

    }
}

class Animal3 {
    void say(){
        System.out.println("I am an animal");
    }
}

class Dog3 extends Animal3 {
}

class Cat3 extends Animal3 {

}

class Fish extends Animal3 {

    @Override
    void say(){
        System.out.println("I am a fish");
    }
}