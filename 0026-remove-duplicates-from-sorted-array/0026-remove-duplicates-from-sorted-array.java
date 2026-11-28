class Solution {
    public int removeDuplicates(int[] nums) {
        int uniqueCountIndex = 0;
        for(int i =1; i < nums.length; i++){
            if(nums[i] != nums[uniqueCountIndex]){
                uniqueCountIndex++;
                nums[uniqueCountIndex] = nums[i];
            }
        }
        return uniqueCountIndex +1;
    }
}