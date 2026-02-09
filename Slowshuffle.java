//11Practical
//4478677
//Miguel Wentzel
import java.util.Random;

 class Main {

    public static int[] slowShuffle(int N) {
        int[] shuffled = new int[N];
        boolean[] isNotPresent = new boolean[N + 1]; // index 1..N

        // Initialize all numbers as not present
        for (int i = 1; i <= N; i++) {
            isNotPresent[i] = true;
        }

        Random rand = new Random();
        int i = 0;

        // Fill first N-1 elements
        while (i < N - 1) {
            int r = rand.nextInt(N) + 1; // random number in [1..N]

            if (isNotPresent[r]) {
                shuffled[i] = r;
                isNotPresent[r] = false;
                i++;
            }
        }

        // Find the last remaining number
        for (int r = 1; r <= N; r++) {
            if (isNotPresent[r]) {
                shuffled[N - 1] = r;
                break;
            }
        }

        return shuffled;
    }

    // Simple test
    public static void main(String[] args) {
        int N = 10;
        int[] result = slowShuffle(N);

        for (int x : result) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}