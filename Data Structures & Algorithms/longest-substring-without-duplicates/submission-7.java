class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap <Character,Integer> s1=new HashMap<>();int i=0;
        int max=0;int count=0;
        if(s.equals(" ")) return 1;
        for(char ch:s.toCharArray()){
        
          if(s1.containsKey(ch)&& s1.get(ch)>=i) {
            i=s1.get(ch)+1;
          }s1.put(ch,count);
          count++; max=Math.max(count-i,max);
           
        }
        return max;
    }
}
