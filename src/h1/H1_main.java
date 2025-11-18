package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray = {5, 6, 7, 10};
        int[] reversedArray = new int[myArray.length];
        int j = 0;

        for (int i = myArray.length-1; i >= 0; i--) {
            reversedArray[j] = myArray[i];
            System.out.println(reversedArray[j] + " ");
            j++;
        }
    }   

}
