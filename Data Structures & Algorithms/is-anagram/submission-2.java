class Solution {
    public boolean isAnagram(String s, String t) {
     HashMap<Character  ,Integer> a= new HashMap<>();
          HashMap<Character  ,Integer> b= new HashMap<>();

     if(s.length()!= t.length())   return false;
     for(char n:s.toCharArray() ){
        a.put(n,a.getOrDefault(n,0)+1);
     }
     for(char n:t.toCharArray()){
                b.put(n,b.getOrDefault(n,0)+1);

     }

   return  a.equals(b);
    }
}
