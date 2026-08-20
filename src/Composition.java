public class Composition {
    static void main() {

    }
}

class Car3 {
    String model;
    int year;
    Engine engine;

    Car3(String model, int year) {
        this.model = model;
        this.year = year;
        this.engine = new Engine();
    }
}

class Engine {
    String model;

}




