class Solution {
    public int findKthLargest(int[] nums, int k) {
        // int n = nums.length;
        // for (int i = 0; i<k; i++){//why arrange full array when we only want till first 2 highest numbers if k is 2. 
        //     int maxIndex = i;
        //     for( int j = i+1; j<n; j++){
        //         if ( nums[j] > nums[maxIndex]){
        //             maxIndex = j;//toh humne maxIndex ko update kardiya pehle 
        //         }
        //     }
        //     int ogValue = nums[i];
        //     nums[i] = nums[maxIndex];//fir 0th position pe max Value daldi 
        //     nums[maxIndex] = ogValue;
        // }
        // return nums[k-1];

        // OPTIMISED SOLUTION

        int min = nums[0];
        int max = nums[0];

        for(int num: nums ){
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        if(k==1) return max;
        if(k==nums.length) return min;
        if(min == max) return min;
        
        int[] frequency = new int[max-min+1];
        for (int num : nums ){
            frequency[num-min]++;
        }

        int count = 0;
        //traverse from max to min :
        for( int num = max; num>=min; num--){
            count += frequency[num-min];
            if(count >= k){//in case all elements are same we use >= k
                return num;
            }
        }
        return 0;
    }
}