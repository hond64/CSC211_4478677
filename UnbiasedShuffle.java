//11Practical
//4478677
//Miguel Wentzel
import java.util.Random;

public class UnbiasedShuffle {

    public static int[] unbiasedShuffle(int N) {
        int[] B = new int[N];
        Random rand = new Random();

        // Create jar with balls 1..N
        for (int i = 0; i < N; i++) {
            B[i] = i + 1;
        }

        int b = 0;
        while (b < N) {
            int r = rand.nextInt(N - b) + b; // range [b..N-1]
            int temp = B[b];
            B[b] = B[r];
            B[r] = temp;
            b++;
        }

        return B;
    }
}