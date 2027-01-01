package basic;

class Solution {
    public int searchInsert(int[] nums, int target) {
        int index=0;
        for (int i=0;i<nums.length;i++){
            if(nums[i]==target){
                index=i;
                break;
            }
        }
           
            if(nums[index]!=target){
                 nums = Arrays.copyOf(nums,nums.length+1 );
            nums[nums.length-1]=target;
             Arrays.sort(nums);
             for(int i=0;i<nums.length;i++){
                if(nums[i]==target){
                    index=i;
                    break;
                }
             }
            }
        
        return index;
    }
}