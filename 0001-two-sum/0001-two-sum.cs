public class Solution {
    public int[] TwoSum(int[] nums, int target) {
        Dictionary<long, int> map = new ();
        for(int i = 0; i<nums.Length; i++){
            long complement = target - nums[i];
            if(map.TryGetValue(complement, out int index)){
                return new int[] { index, i};
            }
            map[nums[i]] = i;
        }
        return [];
    }
}