class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 1;
        int right = 1000000;
        int ans = 0;

        while(left <= right){
            int result =0;
            int divisor = (left+right)/2;

            for (int i = 0; i < nums.length; i++) {
                result += (int) Math.ceil((double) nums[i] / divisor);
            }

            if(result > threshold){
                left = divisor + 1;
            }
            else{
                ans = divisor;
                right = divisor - 1;
            }
        }

        return ans;
    }
}