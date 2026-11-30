class Solution {

    public String getHash(String str){
        int freq[] = new int[26];
        StringBuilder sb = new StringBuilder();
        for(char ch:str.toCharArray()){
            freq[ch-'a']++;
        }
        for(int i=0;i<26;i++){
            sb.append(freq[i]);
            sb.append("$");
        }

        return sb.toString();

    }
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String,Integer> mp = new HashMap<>();
       List<List<String>> res = new ArrayList<>();

       for(int i=0;i<strs.length;i++){
          String key = getHash(strs[i]);

          if(!mp.containsKey(key)){
              mp.put(key,res.size());
              res.add(new ArrayList<String>());
          }

          res.get(mp.get(key)).add(strs[i]);
       }

       return res;

    }
}
