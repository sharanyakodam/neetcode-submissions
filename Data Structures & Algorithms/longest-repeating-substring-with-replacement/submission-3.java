class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character,Integer> s1 = new HashMap<>();

        int l = 0, maxFreq = 0, count = 0;

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            s1.put(ch, s1.getOrDefault(ch, 0) + 1);

            maxFreq = Math.max(maxFreq, s1.get(ch));

            if((i - l + 1) - maxFreq > k) {
                char left = s.charAt(l);
                s1.put(left, s1.get(left) - 1);
                l++;
            }

            count = Math.max(count, i - l + 1);
        }

        return count;
    }
}