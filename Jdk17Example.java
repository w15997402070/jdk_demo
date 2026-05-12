public class Jdk17Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 17 Features ===");
        
        // Switch表达式正式版
        int score = 85;
        String grade = switch (score / 10) {
            case 10 -> "A";
            case 9 -> "B";
            case 8 -> "C";
            default -> {
                System.out.println("  Below average");
                yield "F";
            }
        };
        System.out.println("\nGrade for score 85: " + grade);
        
        // Sealed Classes增强
        System.out.println("\nSealed Classes: permits关键字控制继承");
        
        System.out.println("\n=== JDK 17 Demo Complete ===");
    }
}
