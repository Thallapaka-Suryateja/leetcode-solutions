class Solution {
    public boolean isHappy(int n) {
        int slow = square(n);
        int fast = square(square(n));
        while(slow!=fast){
            slow = square(slow);
            fast = square(square(fast));
            if(slow == 1 || fast == 1){
                return true;
            }
        }
        return slow == 1;
    }
    public int square(int nums){
        int sum =0;
        while(nums>0){
            int x = nums%10;
            sum+=x*x;
            nums=nums/10;
        }
        return sum;
    }
}