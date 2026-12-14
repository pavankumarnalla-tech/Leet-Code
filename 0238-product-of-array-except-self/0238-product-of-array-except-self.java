class Solution {
    public int[] productExceptSelf(int[] nums) {
        int ans[] = new int[nums.length];
        int product = 1;
        int flg=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0 && flg == 0){
                flg = 1;
                continue;
            }

            if(nums[i]==0 && flg == 1){
                product = 0;
                flg = 2;
                break;
            }

            product *= nums[i];
        }

        if(flg == 0){
            for(int i=0; i<nums.length; i++){
                ans[i] = product/nums[i];
            }
        }

        if(flg == 1){
            for(int i=0; i<nums.length; i++){
                if(nums[i] == 0)
                    ans[i] = product;
                else ans[i] = 0;
            }
        }

        if(flg == 2){
            for(int i=0; i<nums.length; i++){
                ans[i] = 0;
            }
        }


        return ans;
    }
}