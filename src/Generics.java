import java.util.ArrayList;

public class Generics {
    static void main() {
        // indicate which type class, method or collection should contain
        // <T> type placeholder that gets replaced with a real type and utilize given methods
        // <String> type argument

        ArrayList<String> fruits = new ArrayList<>();

        Box<String> box = new Box<>();
        box.setItem("apple");
        System.out.println(box.getItem());
    }
}

class Box<T> {
    T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return this.item;
    }
}
