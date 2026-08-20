public class MultiplyElements {
    static void main() {
        int[] numbers = {2,4,5,5,6};

        int product = 1;

        for (int digit : numbers){
            product *= digit;
        }

        System.out.println(product);
    }
}