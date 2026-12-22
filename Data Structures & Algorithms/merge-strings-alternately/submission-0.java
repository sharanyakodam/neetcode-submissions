class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m=word1.length();
        int k=word2.length();
        int n=Math.min(m,k);
        StringBuilder b= new StringBuilder();
        //String b="";
        int i;
        for( i=0;i<n;i++){
            b.append(word1.charAt(i));
            b.append(word2.charAt(i));

        }

        while(i<m){
            b.append(word1.charAt(i));i++;
        }
        while(i<k){
            b.append(word2.charAt(i));i++;
        }



    return b.toString();
    }
}