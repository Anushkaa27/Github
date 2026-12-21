class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums2.length<nums1.length){
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length;
        int n = nums2.length;
        int leftSide = (m + n + 1)/2;
        int low = 0;
        int high = m;

        while(low<=high){
            int partitionA = low + (high-low)/2;
            int partitionB = leftSide - partitionA;
            //last picked elements from nums1 and nums2
            int leftA = (partitionA == 0) ? Integer.MIN_VALUE : nums1[partitionA-1];
            int leftB = (partitionB == 0) ? Integer.MIN_VALUE : nums2[partitionB-1];
            //first picked of right side :
            int rightA = partitionA == m ? Integer.MAX_VALUE : nums1[partitionA];
            int rightB = partitionB == n ? Integer.MAX_VALUE : nums2[partitionB];

            if(leftA<=rightB && leftB <= rightA){
                int leftMax = Math.max( leftA, leftB);
                if((m+n)%2 != 0){
                    return leftMax;
                }
                int rightMin = Math.min(rightA, rightB);
                return ((long) leftMax+ rightMin)/2.0;
            } else if(leftA>rightB){
                high = partitionA-1;//high ko kam krdiya 
            } else {
                low = partitionA +1;//low ko bdha diya 
            }
        }
        return 0.0;
    }
}