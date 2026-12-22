class Solution {
    public void reverseString(char[] s) {
        int i=s.length-1;
        for(int j=0;j<i;j++){
            char temp=s[j];
            s[j]=s[i];
            s[i]=temp;
            i--;
        }
    
    }
}