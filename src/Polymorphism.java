public class Polymorphism {
    public static void main(String[] args) {
        // one interface - but different realizations, the same method behaves different depends on the object
    }
}

interface Vehicle {
    void move();
}

class Car2 implements Vehicle {
    @Override
    public void move() {
        System.out.println("Car 2 move");
    }
}
class Bike implements Vehicle {
    @Override
    public void move() {
        System.out.println("Bike move");
    }
}
