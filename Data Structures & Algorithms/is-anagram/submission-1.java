class Solution {
    public boolean isAnagram(String s, String t) {
      Map<Character,Integer> sMap = new HashMap<>();
      Map<Character,Integer> tMap = new HashMap<>();

      for(char sChar : s.toCharArray()){
          sMap.put(sChar,sMap.getOrDefault(sChar,0)+1);
      }

      for(char tChar : t.toCharArray()){
          tMap.put(tChar,tMap.getOrDefault(tChar,0)+1);
      }

      if(!sMap.equals(tMap)){
          return false;
      }
      else{
        return true;
      }

    }
}
