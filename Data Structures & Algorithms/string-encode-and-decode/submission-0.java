class Solution {
String str1="";
    public String encode(List<String> strs) {
for(String str: strs){
    str1+= str.length()+"#"+str;
        
    }

   return str1; }

    public List<String> decode(String str) {
        List<String> list= new ArrayList<>();
        String s="";int i=0;
while (i < str.length()) {
            // 1. Read the length digits before '#'
                    String lenStr = "";
                            while (str.charAt(i) != '#') {
                                        lenStr += str.charAt(i);
                                                    i++;
                                                            }
                                                                    int len = Integer.parseInt(lenStr);

                                                                                                                                   i++;                                      String word = "";
                                                                                            for (int j = 0; j < len; j++){                                                    word += str.charAt(i);
                  i++;
                           }                                list.add(word);                                                                  }
    
   return list; }
}
