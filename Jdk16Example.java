public class Jdk16Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 16 Features ===");
        
        // Pattern Matching for instanceof
        Object obj = "Hello World";
        
        System.out.println("\nPattern Matching for instanceof:");
        if (obj instanceof String s) {
            System.out.println("  Length: " + s.length());
        }
        
        // 在switch中使用
        Object value = 42;
        String result = switch (value) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            case null -> "null";
            default -> "Unknown";
        };
        System.out.println("\nSwitch with pattern: " + result);
        
        System.out.println("\n=== JDK 16 Demo Complete ===");
    }
}
