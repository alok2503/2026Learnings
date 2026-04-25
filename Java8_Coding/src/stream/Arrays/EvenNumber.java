package stream.Arrays;

import java.util.Arrays;
import java.util.stream.Collectors;

public class EvenNumber {

    static void main() {
        int[] arr = {10,15,8,49,25,98,32};
        Arrays.stream(arr).boxed().filter((num) -> num%2==0)
                .collect(Collectors.toList()).forEach(System.out::println);
    }


}
