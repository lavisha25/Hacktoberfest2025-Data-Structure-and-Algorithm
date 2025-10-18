class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int len = n + m;
        int med1 = (len -1)/2;
        int med2 = len/2;
        int count=0,i=0,j=0,prev=0,curr=0;
        while(count<=med2){
            if(i<n && (j>=m || nums1[i]<=nums2[j])){
                prev = curr;
                curr = nums1[i++];
            }
            else{
                prev = curr;
                curr = nums2[j++];
            }
            count++;
        }
        if(len%2==0) return (prev+curr)/2.0;
        else return curr;
    }
}
