public class VarArgs {
    public static void main(String[] args) {
        add(1,2,3,4);
    }

    static void add(int... numbers){

        for(int n : numbers){
            System.out.println(n);
        }
    }
}
