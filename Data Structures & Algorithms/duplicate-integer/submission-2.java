class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> result = new HashSet<>();
        for(int num:nums){
            result.add(num);
        }

        int diff = result.size() - nums.length;

        if(diff == 0){
            return false;
        }
        else{
            return true;
        }
    }
}