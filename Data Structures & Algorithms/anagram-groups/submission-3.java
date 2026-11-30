class Solution {

    
  
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for(String s:strs){
            char ar[] = s.toCharArray();
            Arrays.sort(ar);
            String sortedS = new String(ar);
            res.putIfAbsent(sortedS,new ArrayList<>());
            res.get(sortedS).add(s);
        }

        return new ArrayList<>(res.values());
    }
}
