class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> s= new HashMap<>();
        List <Integer> r=new ArrayList<>();
        for(int num:nums){
            s.put(num,s.getOrDefault(num,0)+1);

        }
        int  n=nums.length/3;
        for(int num:s.keySet()){
            if(s.getOrDefault(num,0) > n){
                r.add(num);
            }
        }

        return r;





    }
}