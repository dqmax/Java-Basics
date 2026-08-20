public class Abstract {
    static void main() {
        // process of hiding implementation details and show only the essential features
        // they can't be instantiated directly
        // contain abstract methods (must be implemented) and concrete (are inherited)

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(3,3);
        System.out.println(circle.area());
        System.out.println(triangle.area());
        circle.display();
        triangle.display();
    }
}

abstract class Shape {
    abstract double area();

    void display(){
        System.out.println("This is a shape");
    }
}


class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area(){
        return Math.PI * radius * radius;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    @Override
    double area(){
        return (base * height) / 2;
    }
}