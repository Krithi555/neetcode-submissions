class Solution {
    public int longestConsecutive(int[] nums) {

       
       int maxCount=0;
       Set<Integer> res = new HashSet<>();
       
       for(int x:nums){
          res.add(x);
       }

       
       for(int num : res){
            if(!res.contains(num-1)){
                int curr = num;
                
                int count=1;
                while(res.contains(curr+1)){
                      curr++;
                      count++;
                }
                maxCount = Math.max(maxCount,count);
            }
       }
    return maxCount;

    }
}
