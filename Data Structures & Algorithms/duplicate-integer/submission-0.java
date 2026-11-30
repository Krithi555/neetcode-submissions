class Solution {
    public boolean hasDuplicate(int[] nums) {
           
           Set<Integer> res = new HashSet<>();
           for(int i=0;i<nums.length;i++){
                 res.add(nums[i]);
           }
           int diff = nums.length - res.size();
           if(diff==0){
                return false;
           }
           else{
                return true;
           }
    }
}
