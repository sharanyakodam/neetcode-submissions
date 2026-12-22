class MyHashMap {
ArrayList<int []> a;
    public MyHashMap() {
                a= new ArrayList<>();

    }
    
    public void put(int key, int value) {
 for( int i =0;i<a.size();i++) 
            {
                if( a.get(i)[0]== key)
               {
     a.get(i)[1]=value;return ;
            }}
            a.add(new int[]{key, value});
    }
    
    public int get(int key) {
        for(int i=0;i <a.size(

        ) ; i++ ){
                if(a.get(i) [0]== key) return a.get(i)[1];
        }
   return -1; }
    
    public void remove(int key) {
 for (int i = 0;i<a.size(); i++) {

                        if (a.get(i)[0] == key) {
                                        a.remove(i);     return;
                                                                    }
                                                                            }
        
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */