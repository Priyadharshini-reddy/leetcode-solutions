class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int max=nums[0];
        int min=nums[nums.length-1];
        int lb=0;
        int rb=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]<max){
              rb=i;
             
            }else{
                max=nums[i];

            }
        }
         for(int i=nums.length-2;i>=0;i--){
            if(nums[i]>min){
              lb=i;
              
            }else{
                min=nums[i];
            }
        }
        if(lb==0 && rb==0){
            return 0;
        }
        return Math.abs(rb-lb)+1;
    }
}