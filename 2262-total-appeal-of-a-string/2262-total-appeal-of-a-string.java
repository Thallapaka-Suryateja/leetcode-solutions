import java.util.Arrays;

class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];

        Arrays.fill(last, -1);

        long sum = 0;

        for (int i = 0; i < n; i++) {

            int index = s.charAt(i) - 'a';

            sum += (long)(i - last[index]) * (n - i);

            last[index] = i;
        }

        return sum;
    }
}