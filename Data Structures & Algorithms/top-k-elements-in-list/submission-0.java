class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       int[] s= new int[k];
        HashMap <Integer,Integer> a= new HashMap<>();
for(int num: nums)
{
    
        a .put(num,a.getOrDefault(num,0)+1);
    
}int num1;
for( int i=0;i<k;i++){
    int max=0;num1= 0;
for(int num : nums){

if( max<a.getOrDefault(num,0)) {max= a.getOrDefault(num,0);
num1= num;
}
} s[i]= num1;
a.remove( num1);}

 return s;
    }
}
