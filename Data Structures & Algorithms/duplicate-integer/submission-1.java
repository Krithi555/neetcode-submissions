class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> temp = new HashSet<>();
       for(int num : nums){
          temp.add(num);
       }

       int diff = nums.length - temp.size();
       if(diff==0){
         return false;
       }
       else{
           return true;
       }

      
    }
}