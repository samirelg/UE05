package p2;

public class P2_main {
    public static void main(String[] args) {
        int[] numbers = {5, 3, 8, 1, 2};
        int max;
        int minIndex;

        if (numbers.length > 0) {
            max = numbers[0];
        } else {
            System.out.println("Array is empty.");
            return;
        }

        max = numbers[0];
        minIndex = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }

            if (numbers[i] < minIndex) {
                minIndex = numbers[i];
            }
        }

        System.out.println("Größte Zahl: " + max);
        System.out.println("Kleinste Zahl: " + minIndex);
    }
}
