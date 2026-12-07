class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int count_zero = 0;
        int product_without_zero = 1;
        for(int i=0;i<n;i++){
            if(nums[i] == 0){
                count_zero++;
            }
            else{
                product_without_zero *= nums[i];
            }
        }
        int[] result = new int[n];
        for(int i=0;i<n;i++){
            if(nums[i] != 0){
                if(count_zero > 0){
                    result[i] = 0;
                }
                else{
                    result[i] = product_without_zero / nums[i];
                }
            }
            else{     //num[i] == 0
                if(count_zero > 1){
                    result[i] = 0;
                }
                else{
                    result[i] = product_without_zero;
                }
            }
        }
        return result;
    }
}