// class Solution {
//     public int[] twoSum(int[] numbers, int target) {
//         int i=0,j=numbers.length-1;
//         while(i<j){
//             if(numbers[i]+numbers[j]==target)
//                 return new int[]{i+1,j+1};
//             else if(numbers[i]+numbers[j]<target)
//                 i++;
//             else
//                 j--;
//         }


//     return new int[]{};
//     }
// }
public class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int tmp = target - numbers[i];
            if (mp.containsKey(tmp)) {
                return new int[] { mp.get(tmp), i + 1 };
            }
            mp.put(numbers[i], i + 1);
        }
        return new int[0];
    }
}