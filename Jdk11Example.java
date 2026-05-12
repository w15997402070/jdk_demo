public class Jdk11Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 11 Features ===");
        
        // isBlank()
        String str = "   ";
        System.out.println("\nisBlank: " + str.isBlank());

        // lines()
        String text = "line1\nline2\nline3";
        System.out.println("lines():");
        text.lines().forEach(System.out::println);

        // strip(), stripLeading(), stripTrailing()
        String s = "  hello  ";
        System.out.println("\nstrip: '" + s.strip() + "'");
        System.out.println("stripLeading: '" + s.stripLeading() + "'");
        System.out.println("stripTrailing: '" + s.stripTrailing() + "'");

        // repeat()
        System.out.println("\nrepeat: " + "Ha".repeat(3));
        
        // HTTP Client API
        System.out.println("\nHTTP Client API available in JDK 11+");
        
        System.out.println("\n=== JDK 11 Demo Complete ===");
    }
}
