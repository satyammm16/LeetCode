import java.util.*;

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> z=new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            int r=target-numbers[i];
            if(z.containsKey(r)){
                return new int[]{z.get(r)+1,i+1};
            }
            else{
                z.put(numbers[i],i);
            }
        }
        return new int[]{};
    }
}