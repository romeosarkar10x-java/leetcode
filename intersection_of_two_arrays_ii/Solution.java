import java.util.Arrays;

class Solution {
    public int[] intersect(int[] n1, int[] n2) {
        int[] f1 = new int[1001];
        int[] f2 = new int[1001];

        for (int n : n1) {
            f1[n]++;
        }

        for (int n : n2) {
            f2[n]++;
        }

        int[] ans = new int[Math.min(n1.length, n2.length)];

        int i = 0;

        for (int n = 0; n < 1001; n++) {
            if (f1[n] != 0 && f2[n] != 0) {
                for (int l = 0; l < Math.min(f1[n], f2[n]); l++) {
                    ans[i++] = n;
                }
            }
        }

        return Arrays.copyOf(ans, i);
    }

    public static void main(String args[]) {
        { // Test 1
            Solution s = new Solution();
            int[] n1 = { 1, 2, 2, 1 };
            int[] n2 = { 2, 2 };

            System.out.println(Arrays.toString(s.intersect(n1, n2)));
        }

        { // Test 2
            Solution s = new Solution();
            int[] n1 = { 4, 9, 5 };
            int[] n2 = { 9, 4, 9, 8, 4 };

            System.out.println(Arrays.toString(s.intersect(n1, n2)));
        }
    }
}
