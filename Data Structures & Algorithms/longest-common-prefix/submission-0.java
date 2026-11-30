class Solution {
    public String longestCommonPrefix(String[] strs) {
       
        Arrays.sort(strs);

        String first = strs[0];
        String last = strs[strs.length-1];

        int l=0;
      

        while(l<first.length() && l<last.length() && first.charAt(l) == last.charAt(l)){
            

            l++;
          
        }

        return first.substring(0,l);

     
    }
}