class Solution {
    public boolean isAnagram(String s, String t) {
         int freq[] = new int[26];
         if(s.length()!=t.length()){
             return false;
         }
         
         for(char sChar:s.toCharArray()){
             freq[sChar  - 'a']++;
         }
         for(char tChar:t.toCharArray()){
             freq[tChar - 'a']--;
         }

        for(int i=0;i<26;i++){
           if(freq[i]!=0){
              return false;
           }
        }
    return true;
    }
}
