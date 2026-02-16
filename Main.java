// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,

import java.util.Random;
import java.util.Arrays;

// then press Enter. You can now see whitespace characters in your code.
public class Main {
    static long counton3;
    static long counton2A;
    static long counton2B;
    static long countOn;

    public static void main(String[] args) {
        int n = 20;
        int[] X = new int[n];
        Random rand = new Random();
        int countP = 0;
        int countM = 0;
        for (int i = 0; i< n;i++){
            int value = rand.nextInt(n) + 1;
            if (rand.nextBoolean()){
                value = -value;
            }
            X[i] = value;
            if (value < 0){
                countM += 1;
            } else {
                countP += 1;
            }
        }
        for (int x : X){
            System.out.println(x + " ");
        }
        System.out.println(Arrays.toString(X));
        int N = X.length;
        System.out.println(mscOn3(X)  + " MSCON3");
        System.out.println(mscOn2A(X));
        System.out.println(mscOn2B(X));
        System.out.println(mscOn(X));


    }
    public static int mscOn3(int[] arr){
        int n = arr.length;
        int maxsofar = 0;
        counton3 = 0;

        for (int low = 0; low < n;low++){
            for (int high = low; high < n; high++){
                int sum = 0;
                for (int r = low;  r < high;r++){
                    sum += arr[r];
                    counton3++;
                    if ( sum > maxsofar){
                        maxsofar = sum;
                    }
                }
            }
        }
        return maxsofar;
    }
    public static int mscOn2A(int[] arr){
        int n = arr.length;
        int maxsofar = 0;
        counton2A = 0;
        for (int low = 0; low < n;low++){
            int sum = 0;
            for (int r = low;r < n; r++){
                sum += arr[r];
                counton2A++;
                if ( sum > maxsofar){
                    maxsofar = sum;
                }

            }
        }
        return maxsofar;
    }
    public static int mscOn2B(int[] arr) {
        int n = arr.length;
        counton2B =0;
        int[] sumto = new int[n + 1];
        for (int i = 1; i < n; i++) {
            sumto[i] = sumto[i - 1] + sumto[i];
        }

            int maxsofar = 0;
            for (int low = 0; low < n; low++){
                for (int high = low; high < n; high++){

                    int sum = sumto[high]-sumto[low];
                    counton2B++;
                    if( sum > maxsofar){
                        maxsofar = sum;
                    }
                }
            }
            return maxsofar;


    }
    public static int mscOn(int[] arr){
        int n = arr.length;
        double maxsofar = 0.0;
        double maxtohere = 0.0;
        countOn = 0;
        for (int i = 0; i < n; i++){
            maxtohere = Math.max(maxtohere + arr[i],0.0);
            countOn++;
            maxsofar = Math.max(maxsofar,maxtohere);
        }
        return (int)(maxsofar);

    }
}