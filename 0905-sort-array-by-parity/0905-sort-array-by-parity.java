class Solution {
    public int[] sortArrayByParity(int[] nums) {

        int[] result = new int[nums.length];

        int n = nums.length;

        int index =0;

        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                result[index++] = nums[i];
            }
        }

        for(int i = 0; i < n ; i++){
            if(nums[i]%2 != 0){
                result[index++] = nums[i];
            }
        }

        return result;

    }
}