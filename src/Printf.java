public class Printf {
    public static void main(String[] args) {
        System.out.printf("Hello %s, your age is %d years \n", "Max", 20);
        System.out.printf("First letter of the alphabet is %c \n", 'A');
        System.out.printf("Your height is %f \n", 1.50);

//        String a = "Hello";
//        String b = "Hello";
        String a = new String("Hello");
        String b = new String("Hello");

        System.out.println(b);
        System.out.println(a);
        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
