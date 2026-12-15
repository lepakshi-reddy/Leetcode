class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int n=nums.length;
       int mc=0;
       int cc=0;
       for(int i=0;i<n;i++){
        if(nums[i]==1){
            cc++;
            mc=Math.max(mc,cc);
        }
        else{
            cc=0;
        }
       }
        return mc;
       }
    }