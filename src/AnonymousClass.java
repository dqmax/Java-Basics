public class AnonymousClass {
    static void main() {
        Doggy doggy1 = new Doggy();
        Doggy doggy2 = new Doggy(){
            @Override
            void move(){
                System.out.println("Doggy is moving");
            }
        };

        doggy1.move();
        doggy2.move();
    }
}

class Doggy {
    void move() {
        System.out.println("Dog move");
    }
}