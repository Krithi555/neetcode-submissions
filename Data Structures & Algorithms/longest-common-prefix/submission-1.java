class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length-1];

        StringBuilder res = new StringBuilder();
        int l=0;
        int r=0;

        while(l<first.length() && r<last.length()){
            if(first.charAt(l) == last.charAt(r)){
                res.append(first.charAt(l));
            }
            else{
                break;
            }
            l++;
            r++;
        }

        return res.toString();
    }
}