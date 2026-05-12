import java.util.*;

public class Jdk10Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 10 Features ===");
        
        // var关键字 - 局部变量类型推断
        var list = new ArrayList<String>();
        list.add("Hello");
        list.add("World");
        System.out.println("\nvar list: " + list);

        var map = new HashMap<String, Integer>();
        map.put("one", 1);
        map.put("two", 2);
        System.out.println("var map: " + map);

        var number = 42;
        System.out.println("var number: " + number);

        // for循环中的var
        System.out.println("\nfor-each with var:");
        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        
        System.out.println("\n=== JDK 10 Demo Complete ===");
    }
}
