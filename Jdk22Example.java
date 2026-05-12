import java.util.*;

public class Jdk22Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 22 Features ===");
        
        // Unnamed Patterns
        var list = List.of(1, 2, 3);
        System.out.println("\nUnnamed pattern in for-each:");
        for (var _ : list) {
            System.out.println("  Element");
        }
        
        // Unnamed pattern in instanceof
        Object obj = "test";
        if (obj instanceof String _) {
            System.out.println("\nIt's a string (unnamed pattern)");
        }
        
        // String Templates (预览 - 需要启用预览)
        System.out.println("\nString Templates available as preview");
        String name = "World";
        // STR."Hello, \(name)!" - 需要预览模式
        
        System.out.println("\n=== JDK 22 Demo Complete ===");
    }
}
