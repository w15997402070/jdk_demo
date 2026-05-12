import java.util.*;
import java.util.concurrent.*;

public class Jdk25Example {
    public static void main(String[] args) throws Exception {
        System.out.println("=== JDK 25 Features ===");
        
        // Virtual Threads增强
        System.out.println("\nVirtual Threads (matured):");
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 1000; i++) {
                final int id = i;
                executor.submit(() -> {
                    // 模拟工作
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
            Thread.sleep(500);
            System.out.println("  Submitted and running 1000 virtual threads");
        }
        
        // Stream Gatherers概念
        System.out.println("\nStream Gatherers:");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // 使用自定义gatherer进行窗口操作
        List<List<Integer>> windows = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        for (int num : numbers) {
            current.add(num);
            if (current.size() == 3) {
                windows.add(new ArrayList<>(current));
                current.clear();
            }
        }
        if (!current.isEmpty()) {
            windows.add(current);
        }
        
        System.out.println("  Windowed groups: " + windows);
        
        System.out.println("\n=== JDK 25 Demo Complete ===");
    }
}
