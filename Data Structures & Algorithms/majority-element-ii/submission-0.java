class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer,Integer> tmp = new HashMap<>();
        for(int num:nums){
            tmp.put(num,tmp.getOrDefault(num,0)+1);
        }
        int n = nums.length;
        int freq = n/3;
        List<Integer> res = new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if(tmp.get(nums[i]) > freq){

                if(!res.contains(nums[i])){
                     res.add(nums[i]);
                }
                
            }

    }

    return res;
}
}