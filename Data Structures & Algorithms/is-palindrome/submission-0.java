class Solution {
    public boolean isPalindrome(String s) {
        String b="";s=s.toLowerCase();
       

        for(char ch:s.toCharArray()){
            if(Character.isLetterOrDigit(ch))
            b+=ch;
        }
      int j=b.length()-1;
       for(int i=0;i<b.length()/2;i++){
       
            if(b.charAt(i)!=b.charAt(j)) return false;
        j--;


       }
             return true;
        

        
       
    }
}
