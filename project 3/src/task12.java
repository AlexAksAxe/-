import java.util.Random;

public class task12 {
    public static void main ( String[] args ) {

        int n = 10;
        double[] arr = new double[n];
        Random ran = new Random();

        for ( int i = 0; i < n; i++ ) {
            arr[i] = ran.nextDouble();
        }

        for ( int i = 0; i < n; i++ ) {
            System.out.println ( arr[i] + " " );
        }

        System.out.println("отсортированные:");

        for ( int i = 0; i < n - 1; i++ ) {
            for ( int j = 0; j < n - i - 1; j++ ) {
                if ( arr[j] > arr[j + 1] ) {
                    double t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }
        for ( int i = 0; i < n; i++ ) System.out.println ( arr[i] + " " );
    }
}
