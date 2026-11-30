class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int winfreq[] = new int[26];
        int s1freq[] = new int[26];

        int left=0;

        for(char ch:s1.toCharArray()){
            s1freq[ch-'a']++;
        }
        for(int right=0;right<s2.length();right++){
            winfreq[s2.charAt(right)-'a']++;

            if(right-left+1>=s1.length()){
                 if(Arrays.equals(winfreq,s1freq)){
                  return true;
                }
                winfreq[s2.charAt(left)-'a']--;
                left++;
            }
           
        }
        

        return false;
    }
}
