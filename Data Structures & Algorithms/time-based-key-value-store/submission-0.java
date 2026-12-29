class TimeMap {
    HashMap<String ,ArrayList<Pair>> h=new HashMap<>();
    class Pair{

        String value;
        int timestamp;
        Pair(String value, int timestamp){
            this.value=value;
            this.timestamp=timestamp;
        }
    }
    public TimeMap() {
      //  TimeMap timeMap = new TimeMap();
    }
    
    public void set(String key, String value, int timestamp) {
        h.putIfAbsent(key,new ArrayList<>());
        h.get(key).add(new Pair(value,timestamp));
       
    }
    
    public String get(String key, int timestamp) {
        if(!h.containsKey(key)) return "";
        int l=0;
        ArrayList<Pair> a=h.get(key);
        int r=a.size()-1;int mid;String ans="";
        while(l<=r){
            mid=l+(r-l)/2;
            if(a.get(mid).timestamp <=timestamp){
                ans=a.get(mid).value;
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return ans;
    }
}
