import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Lambda {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.forEach(number -> System.out.println(number));

        List<Integer> cubedEvenNumbers = numbers.stream()
        .filter(n -> n%2 == 0)
        .map(n -> n*n*n)
        .toList();
        System.out.println("Cubed even numbers: " + cubedEvenNumbers);
        /* 
        Operation	Purpose	Example
        filter()	Filter elements	n -> n > 10
        map()	Transform elements	n -> n * 2
        sorted()	Sort elements	sorted()
        distinct()	Remove duplicates	distinct()
        limit()	Limit results	limit(5)
        count()	Count elements	count()
        reduce()	Aggregate values	Sum
        flatMap()	Flatten nested structures	List of lists
        collect()	Collect results	To List
 */
        
        List<String> names =
    Arrays.asList("sam", "john");

    List<String> upper = names.stream()
        .map(String::toUpperCase)
        .collect(Collectors.toList());
    System.out.println("Uppercase names: " + upper);

    List<List<Integer>> nested = Arrays.asList(
    Arrays.asList(1, 2),
    Arrays.asList(3, 4)
    );

    List<Integer> flat = nested.stream()
        .flatMap(List::stream)
        .collect(Collectors.toList());
    System.out.println("Flattened list: " + flat);

    List<Integer> nums =
    Arrays.asList(1, 2, 3, 4, 5);

    int sum = nums.stream()
        .reduce(0, Integer::sum);

    System.out.println(sum);
}
}