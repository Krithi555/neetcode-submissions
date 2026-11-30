class Solution {
    public String getHash(String str){
        int MAX_LEN = 26;
        int[] freq = new int[MAX_LEN];
        StringBuilder sb = new StringBuilder();
        for(char ch : str.toCharArray()){
            freq[ch-'a']++;
        }
          for(int i=0;i<MAX_LEN;i++){
              sb.append(freq[i]);
              sb.append("$");
          }

          return sb.toString();
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String,Integer> tmp = new HashMap<>();
       
        for(int i=0;i<strs.length;i++){
             String key = getHash(strs[i]);
            if(!tmp.containsKey(key)){
                tmp.put(key,res.size());
                res.add(new ArrayList<>());
            }
            res.get(tmp.get(key)).add(strs[i]);
        }
        return res;
    }
}
