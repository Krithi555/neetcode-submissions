class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> res = new HashSet<>();
        for(int num:nums){
            res.add(num);
        }

        int diff = nums.length-res.size();

        return diff==0?false:true;
    }
}