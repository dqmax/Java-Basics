public class FindMatches {
    static void main() {
        int[] firstArray = {1,2,4,5,7};
        int[] secondArray = {1,2,3,4,5};

        for (int digit : firstArray){
            for (int digit2 : secondArray){
                if(digit == digit2){
                    System.out.print(digit+" ");
                }
            }
        }
    }
}
