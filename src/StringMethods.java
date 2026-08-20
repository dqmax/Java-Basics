public class StringMethods {
    public static void main(String[] args) {

        String name = "aBc";
        String name2 = "   Anagram   ";

        System.out.println(name.length());
        System.out.println(name.charAt(2));
        System.out.println(name.indexOf("a"));

        System.out.println(name.lastIndexOf("a"));
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name2);
        System.out.println(name2.trim());
        System.out.println(name.isEmpty());
        System.out.println(name.equals(name2));
        System.out.println(name.replace('a', 'A'));
    }
}

