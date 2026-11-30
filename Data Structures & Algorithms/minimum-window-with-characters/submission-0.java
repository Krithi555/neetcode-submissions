class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> needMap = new HashMap<>();
        Map<Character,Integer> winMap = new HashMap<>();

        for(char ch:t.toCharArray()){
            
            needMap.put(ch,needMap.getOrDefault(ch,0)+1);

        }

        int have=0;
        int need = needMap.size();
        int minLength = Integer.MAX_VALUE;
        int length=0;

        int start=0;

        
        int left=0;
        for(int right=0;right<s.length();right++){

            winMap.put(s.charAt(right),winMap.getOrDefault(s.charAt(right),0)+1);

            if(needMap.containsKey(s.charAt(right)) && needMap.get(s.charAt(right)).intValue() ==winMap.get(s.charAt(right)).intValue()){
                have++;
            }

            while(have==need){

                if(right-left+1<=minLength){
                   length = right-left+1;
                   minLength = Math.min(minLength,length);
                    start=left;
            }
               winMap.put(s.charAt(left),winMap.getOrDefault(s.charAt(left),0)-1);
                if(needMap.containsKey(s.charAt(left)) && winMap.get(s.charAt(left)).intValue() < needMap.get(s.charAt(left)).intValue()){
                
                    have--;
                    
                }
                left++;
               
            }

            
        }

        return minLength==Integer.MAX_VALUE?"":s.substring(start,start+minLength);
    }
}
