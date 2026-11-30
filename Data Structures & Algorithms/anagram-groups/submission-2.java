class Solution {

    public String getKey(String str){
        int len = 26;
        int freq[] = new int[26];

        for(char ch : str.toCharArray()){
            freq[ch-'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for(int i=0;i<len;i++){
            sb.append(freq[i]);
            sb.append("$");
        }

        return sb.toString();
    }
  
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String,Integer> keyMap = new HashMap<>();
        for(String str:strs){
            String key = getKey(str);
            if(!keyMap.containsKey(key)){
               keyMap.put(key,res.size());
               res.add(new ArrayList<>());
            }
            res.get(keyMap.get(key)).add(str);

        }

        return res;
    }
}
