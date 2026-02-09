//11Practical
//4478677
//Miguel Wentzel
import java.util.HashMap;
import java.util.Map;

public class Counting {

    
    private static String makeKey(int[] triple) {
        return "" + triple[0] + triple[1] + triple[2];
    }

    public static void main(String[] args) {

        int trials = 60000;

        // Dictionaries for counting
        Map<String, Integer> biasedDict = new HashMap<>();
        Map<String, Integer> unbiasedDict = new HashMap<>();

        // Repeat experiment
        for (int i = 0; i < trials; i++) {

            int[] biased = BiasedShuffle.biasedShuffle(3);
            int[] unbiased = UnbiasedShuffle.unbiasedShuffle(3);

            String keyBiased = makeKey(biased);
            String keyUnbiased = makeKey(unbiased);

           
            if (!biasedDict.containsKey(keyBiased)) {
                biasedDict.put(keyBiased, 1);
            } else {
                biasedDict.put(keyBiased, biasedDict.get(keyBiased) + 1);
            }

         
            if (!unbiasedDict.containsKey(keyUnbiased)) {
                unbiasedDict.put(keyUnbiased, 1);
            } else {
                unbiasedDict.put(keyUnbiased, unbiasedDict.get(keyUnbiased) + 1);
            }
        }

        // Output results
        System.out.println("Biased shuffle results:");
        for (String key : biasedDict.keySet()) {
            System.out.println(key + " " + biasedDict.get(key));
        }

        System.out.println("\nUnbiased shuffle results:");
        for (String key : unbiasedDict.keySet()) {
            System.out.println(key + " " + unbiasedDict.get(key));
        }
    }
}