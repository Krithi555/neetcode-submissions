class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> tmp = new HashMap<>();
        for(int num:nums){
            
                tmp.put(num,tmp.getOrDefault(num,0)+1);
            
        }

        int freq = nums.length/2;

        for(int num:nums){
            if(tmp.get(num)>freq){
                return num;
            }
        }

        return -1;


    }
}