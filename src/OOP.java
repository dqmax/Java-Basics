class Expert {
    String name = "Alex";
    int age = 25;

    void work() {
        System.out.println("Hello " + name);
    }

    void stop() {
        System.out.println("Bye " + name);
    }
}

public class OOP {
    public static void main(String[] args) {

        Expert expert = new Expert();

        System.out.println(expert.name);
        expert.work();
        expert.stop();
    }
}


