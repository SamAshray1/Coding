package coding;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class TwoSum {
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(2, 7, 11, 15);
        int target = 9;

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.size(); i++){
            int targetVal = target - nums.get(i);
            if(map.containsKey(targetVal))
                System.out.println(nums.get(i)+ " + " + targetVal);
            else
                map.put(nums.get(i), i);
        }
    }
}
