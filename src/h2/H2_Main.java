package h2;

public class H2_Main {
    public static void main(String[] args) {
        int n = 12345678;
        int digits = 0;
        int[] a = new int [9];
        int zahl;
        int n_temp = n; 

        do {
            digits++;
            n = n / 10;
        } while (n > 0);
        
        System.out.println("Anzahl Ziffern: " + digits);

        for (int i = a.length-1; i >= 0; i--) {

            zahl = n_temp % 10;
            n_temp = n_temp / 10;

            a[i] = zahl;
        }

        for (int j = 0; j <= a.length-1; j++) {

            System.out.print(a[j]);
        }

        System.out.println();
    }
}