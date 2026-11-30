class Solution {

    public int getMax(List<Integer> tmp){
        int max=tmp.get(0);
        for(int num:tmp){
            if(num>max){
                max=num;
            }
        }

        return max;
    }
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> tmp = new ArrayList<>();
        List<Integer> res = new ArrayList<>();

for (int right = 0; right < nums.length; right++) {
    tmp.add(nums[right]);

    if (tmp.size() == k) {
        res.add(getMax(tmp));
        tmp.remove(0); // Slide window by removing the first (leftmost) element
    }
}
int result[] = new int[res.size()];
 
 for(int i=0;i<res.size();i++){
 
   result[i] = res.get(i);
 }

 return result;

    }
}
