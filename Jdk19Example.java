public class Jdk19Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 19 Features ===");
        
        // Virtual Threads (预览)
        Thread vThread = Thread.ofVirtual().start(() -> {
            System.out.println("Virtual thread: " + Thread.currentThread());
        });
        try {
            vThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // 创建多个虚拟线程
        System.out.println("\nCreating 10 virtual threads:");
        for (int i = 0; i < 10; i++) {
            final int id = i;
            Thread.startVirtualThread(() -> {
                System.out.println("  VT-" + id + " running on " + Thread.currentThread());
            });
        }
        
        // 等待所有线程完成
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n=== JDK 19 Demo Complete ===");
    }
}
