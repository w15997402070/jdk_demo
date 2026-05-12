import java.util.*;

public class Jdk9Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 9 Features ===");
        
        // List.of() - 不可变列表
        List<String> list = List.of("A", "B", "C");
        System.out.println("\nList.of: " + list);

        // Set.of() - 不可变集合
        Set<Integer> set = Set.of(1, 2, 3);
        System.out.println("Set.of: " + set);

        // Map.of() - 不可变Map
        Map<String, Integer> map = Map.of("one", 1, "two", 2);
        System.out.println("Map.of: " + map);

        // Map.ofEntries()
        Map<String, Integer> map2 = Map.ofEntries(
            Map.entry("a", 1),
            Map.entry("b", 2)
        );
        System.out.println("Map.ofEntries: " + map2);
        
        // 私有接口方法
        System.out.println("\nCalculator: " + Calculator.add(5, 3));
        
        System.out.println("\n=== JDK 9 Demo Complete ===");
    }
    
    interface Calculator {
        static int add(int a, int b) {
            return calculate(a, b);
        }
        
        private static int calculate(int a, int b) {
            return a + b;
        }
    }
}
