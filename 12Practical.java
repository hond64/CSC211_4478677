//Miguel Wentzel
//4478677
//12Practical
import java.util.Random;
import java.util.Arrays;

public class Main {
    static long counton3;
    static long counton2A;
    static long counton2B;
    static long countOn;

    public static void main(String[] args) {

        int[] sizes = {100,1000,10000,100000,1000000};
        Random rand = new Random();

        System.out.printf("%-10s %-15s %-15s %-15s %-15s\n",
                "n","O(n3)","O(n2)","O(n2)","O(n)");

        for (int n : sizes) {

            int[] X = new int[n];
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

            if (n <= 10000) {
                mscOn3(X);
                mscOn2A(X);
                mscOn2B(X);
            } else {
                counton3 = 0;
                counton2A = 0;
                counton2B = 0;
            }

            mscOn(X);

            System.out.printf("%-10d %-15d %-15d %-15d %-15d\n",
                    n,counton3,counton2A,counton2B,countOn);
        }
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
        sumto[0] = 0;
        for (int i = 1; i <= n; i++) {
            sumto[i] = sumto[i - 1] + arr[i - 1];
        }

        int maxsofar = 0;

        for (int low = 0; low < n; low++){
            for (int high = low; high < n; high++){
                int sum = sumto[high + 1] - sumto[low];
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
