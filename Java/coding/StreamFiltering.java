package coding;

import java.util.Arrays;
import java.util.List;

public class StreamFiltering {
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(10, 15, 20, 25, 30, 35);

        List<Integer> filtered = nums.stream()
        .filter(n -> n%10 == 0)
        .map(n -> n*2)
        .sorted()
        .toList();
        System.out.println("Transformed list: " + filtered);
    }
    
}
