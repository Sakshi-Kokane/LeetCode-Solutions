
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int coverage = 0;

        // Step 2: Traverse the road
        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0) {
                count++;

                // Install bulb at i+1 (or at last position)
                int pos = Math.min(i + 1, n - 1);

                int right = Math.min(n - 1, pos + 1);

                // Current position becomes illuminated immediately
                coverage++;

                // Remove coverage after the bulb's right boundary
                diff[right + 1]--;
            }
        }

        return count;
    }
}
