public class ObjectsArray {
    public static void main(String[] args) {
        Car car1 = new Car("Black", "Porsche");
        Car car2 = new Car("Yellow", "Dacia");
        Car car3 = new Car("Green", "Lamborghini");

        Car[] cars = {car1, car2, car3};

        for (Car car : cars) {
            car.drive();
        }
    }
}

class Car {
    String model;
    String color;

    Car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    public void drive(){
        System.out.println("Driving " + this.color + " " + this.model);
    }
}
