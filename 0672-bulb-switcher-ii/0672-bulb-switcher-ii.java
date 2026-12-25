import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        HashSet<String> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int[] bulbs = new int[n + 1];
            Arrays.fill(bulbs, 1);

            for (int i = 1; i <= n; i++) {

                // Button 1: All bulbs
                if ((mask & 1) != 0) {
                    bulbs[i] ^= 1;
                }

                // Button 2: Even bulbs
                if ((mask & 2) != 0 && i % 2 == 0) {
                    bulbs[i] ^= 1;
                }

                // Button 3: Odd bulbs
                if ((mask & 4) != 0 && i % 2 != 0) {
                    bulbs[i] ^= 1;
                }

                // Button 4: 3k + 1
                if ((mask & 8) != 0 && i % 3 == 1) {
                    bulbs[i] ^= 1;
                }
            }

            StringBuilder state = new StringBuilder();

            for (int i = 1; i <= n; i++) {
                state.append(bulbs[i]);
            }

            set.add(state.toString());
        }

        return set.size();
    }
}