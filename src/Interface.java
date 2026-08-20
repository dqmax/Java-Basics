public class Interface {
    public static void main(String[] args){}
    // interface - a contract that specifies certain methods and implementing classes must define them.
    // supports multiple inheritance

    Zombie zombie = new Zombie();
    Monkey monkey = new Monkey();
}

interface Character {
    void walk();
    void run();
}

class Zombie implements Character {
    @Override
    public void walk() {
        System.out.println("Zombie walk");
    }
    @Override
    public void run() {
        System.out.println("Zombie run");
    }
}

class Monkey implements Character {
    @Override
    public void walk() {
        System.out.println("Monkey walk");
    }
    @Override
    public void run() {
        System.out.println("Monkey run");
    }
}
