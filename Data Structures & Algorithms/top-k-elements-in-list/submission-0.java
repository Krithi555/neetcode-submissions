class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freqCount = new HashMap<>();
        //ArrayList<Integer> res = new ArrayList<>();
        //int result[] = new int[nums.length];
        //int count = 0;
        for(int i=0;i<nums.length;i++){
            freqCount.put(nums[i],freqCount.getOrDefault(nums[i],1)+1);
        }

        List<int[]> arr = new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry : freqCount.entrySet()){
            arr.add(new int[]{entry.getValue(),entry.getKey()});

        }
        arr.sort((a,b) -> (b[0] - a[0]));

        int res[] = new int[k];
        for(int i=0;i<k;i++){
            res[i] = arr.get(i)[1];
        }

        return res;

        


    }
}
