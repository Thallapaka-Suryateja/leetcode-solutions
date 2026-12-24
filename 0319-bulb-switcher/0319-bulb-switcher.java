class Solution {
    public int bulbSwitch(int n) {
        int left = 0;
        int right = n;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(mid == 0 || mid <= n / mid) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }
}