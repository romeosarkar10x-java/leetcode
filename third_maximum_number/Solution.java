class Solution {
    int m1 = Integer.MIN_VALUE, m2 = Integer.MIN_VALUE, m3 = Integer.MIN_VALUE;
    boolean found1 = false, found2 = false, found3 = false;

    public int thirdMax(int[] nums) {
        for (int n : nums) {
            decide(n);
        }

        if (found3) {
            return m3;
        }

        return m1;
    }

    public void decide(int n) {
        if (n > m1) {
            m3 = m2;
            m2 = m1;
            m1 = n;

            found3 = found2;
            found2 = found1;
            found1 = true;
        } else if (n == m1) {
            found1 = true;
        } else if (n > m2) {
            m3 = m2;
            m2 = n;

            found3 = found2;
            found2 = true;
        } else if (n == m2) {
            found2 = true;
        } else if (n > m3) {
            m3 = n;

            found3 = true;
        } else if (n == m3) {
            found3 = true;
        }
    }

    public static void main(String[] args) {
        { // Test 1
            Solution s = new Solution();
            int[] nums = { 3, 2, 1 };

            System.out.println(s.thirdMax(nums));
        }

        { // Test 2
            Solution s = new Solution();
            int[] nums = { 1, 2 };

            System.out.println(s.thirdMax(nums));
        }

        { // Test 3
            Solution s = new Solution();
            int[] nums = { 2, 2, 3, 1 };

            System.out.println(s.thirdMax(nums));
        }

        { // Test 4
            Solution s = new Solution();
            int[] nums = { 1, 2, 2, 5, 3, 5 };

            System.out.println(s.thirdMax(nums));
        }
    }
}
