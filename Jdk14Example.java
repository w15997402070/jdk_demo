// Records - JDK 14特性
public record Person(String name, int age) {
    // 自动生成构造器、getter、equals、hashCode、toString
}

public class Jdk14Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 14 Features ===");
        
        // Records
        Person person = new Person("Alice", 30);
        System.out.println("\nRecord Person:");
        System.out.println("  name(): " + person.name());
        System.out.println("  age(): " + person.age());
        System.out.println("  toString(): " + person);
        
        // Switch表达式
        int day = 3;
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Unknown";
        };
        System.out.println("\nSwitch expression - Day type: " + dayType);
        
        System.out.println("\n=== JDK 14 Demo Complete ===");
    }
}
