import java.util.*;
import java.util.stream.*;

public class Jdk8Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 8 Features ===");
        
        // Lambda表达式
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("\nLambda forEach:");
        names.forEach(name -> System.out.println("Hello, " + name));

        // 方法引用
        System.out.println("\nMethod reference:");
        names.forEach(System.out::println);

        // Stream API
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("\nEven numbers sum: " + sum);

        // Optional
        Optional<String> optional = Optional.ofNullable(null);
        System.out.println("\nOptional default: " + optional.orElse("default"));
        
        Optional<String> present = Optional.of("present");
        System.out.println("Optional present: " + present.get());
        
        System.out.println("\n=== JDK 8 Demo Complete ===");
    }
}
