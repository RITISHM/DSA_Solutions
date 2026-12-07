class Solution {
    public int findDuplicate(int[] nums) {
        int i = nums[0];
        int j = nums[nums[0]];
        while(i!=j){
            i = nums[i];
            j = nums[nums[j]];
        } 
        i = 0;
        while(i!=j){
            i = nums[i];
            j = nums[j];
        }
        return  i;
    }
}