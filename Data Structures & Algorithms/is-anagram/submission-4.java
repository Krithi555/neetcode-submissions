class Solution {
    public boolean isAnagram(String s, String t) {


        if(s.length()!=t.length()){
            return false;
        }


        Map<Character,Integer> sMap = new HashMap<>();
        Map<Character,Integer> tMap = new HashMap<>();
        char sArray[] = s.toCharArray();
        for(char ch:sArray){
            sMap.put(ch,sMap.getOrDefault(ch,0)+1);
        }
        char tArray[] = t.toCharArray();
        for(char ch:tArray){
            tMap.put(ch,tMap.getOrDefault(ch,0)+1);
        }


        
          
        return sMap.equals(tMap);   


    }
}
