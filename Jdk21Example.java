import java.util.concurrent.*;

public class Jdk21Example {
    public static void main(String[] args) throws Exception {
        System.out.println("=== JDK 21 Features ===");
        
        // Virtual Threads正式版
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    System.out.println("Task " + taskId +
                        " on " + Thread.currentThread());
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
            // 等待所有任务完成
            Thread.sleep(2000);
        }
        
        // Record Patterns
        System.out.println("\nRecord Patterns:");
        Object obj = new Point(10, 20);
        if (obj instanceof Point(int x, int y)) {
            System.out.println("  Point: x=" + x + ", y=" + y);
        }
        
        System.out.println("\n=== JDK 21 Demo Complete ===");
    }
    
    record Point(int x, int y) {}
}
