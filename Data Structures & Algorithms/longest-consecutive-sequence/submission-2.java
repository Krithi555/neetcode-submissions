class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> res = new HashSet<>();
        for(int num:nums){
            res.add(num);
        }
 
        int maxCount=0;
        for(int num:res){
            if(!res.contains(num-1)){
               int curr = num;
               int count = 1;
               while(res.contains(curr+1)){
                    count++;
                    curr++;
               }

               maxCount = Math.max(maxCount,count);
            }
        }

        return maxCount;
    }
}