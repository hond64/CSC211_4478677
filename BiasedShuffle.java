import java.util.Random;

//11Practical
//4478677
//Miguel Wentzel
public class BiasedShuffle {

    public static int[] biasedShuffle(int N) {
        int[] shuffled = new int[N];
        Random rand = new Random();

        // Fill array with 1..N
        for (int i = 0; i < N; i++) {
            shuffled[i] = i + 1;
        }

        // Incorrect shuffling
        for (int i = 0; i < N; i++) {
            int r = rand.nextInt(N); // WRONG: should shrink range
            int temp = shuffled[i];
            shuffled[i] = shuffled[r];
            shuffled[r] = temp;
        }

        return shuffled;
    }
}