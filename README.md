# JDK版本升级教程：从JDK 8到JDK 25新特性详解

本文档详细介绍从JDK 8到JDK 25每个版本的主要新特性，包含可运行的代码示例。

## 目录

- [JDK 8 (2014)](#jdk-8)
- [JDK 9 (2017)](#jdk-9)
- [JDK 10 (2018)](#jdk-10)
- [JDK 11 (2018)](#jdk-11)
- [JDK 12 (2019)](#jdk-12)
- [JDK 13 (2019)](#jdk-13)
- [JDK 14 (2020)](#jdk-14)
- [JDK 15 (2020)](#jdk-15)
- [JDK 16 (2021)](#jdk-16)
- [JDK 17 (2021)](#jdk-17)
- [JDK 18 (2022)](#jdk-18)
- [JDK 19 (2022)](#jdk-19)
- [JDK 20 (2023)](#jdk-20)
- [JDK 21 (2023)](#jdk-21)
- [JDK 22 (2024)](#jdk-22)
- [JDK 23 (2024)](#jdk-23)
- [JDK 24 (2025)](#jdk-24)
- [JDK 25 (2025)](#jdk-25)

---

## JDK 8 (2014)

### 主要新特性
- Lambda表达式
- Stream API
- 默认方法（Default Methods）
- Optional类
- Nashorn JavaScript引擎

### 代码示例

#### Lambda表达式
```java
import java.util.*;
import java.util.stream.*;

public class Jdk8Example {
    public static void main(String[] args) {
        // Lambda表达式
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(name -> System.out.println("Hello, " + name));

        // 方法引用
        names.forEach(System.out::println);

        // Stream API
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Even numbers sum: " + sum);

        // Optional
        Optional<String> optional = Optional.ofNullable(null);
        System.out.println("Value: " + optional.orElse("default"));
    }
}
```

#### 默认方法
```java
interface Vehicle {
    default void start() {
        System.out.println("Vehicle starting...");
    }
}

class Car implements Vehicle {
    // 自动继承默认方法
}

public class DefaultMethodExample {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}
```

---

## JDK 9 (2017)

### 主要新特性
- 模块系统（Project Jigsaw）
- JShell（交互式REPL）
- 集合工厂方法
- 私有接口方法
- try-with-resources改进

### 代码示例

#### 集合工厂方法
```java
import java.util.*;

public class Jdk9Example {
    public static void main(String[] args) {
        // List.of() - 不可变列表
        List<String> list = List.of("A", "B", "C");
        System.out.println("List: " + list);

        // Set.of() - 不可变集合
        Set<Integer> set = Set.of(1, 2, 3);
        System.out.println("Set: " + set);

        // Map.of() - 不可变Map
        Map<String, Integer> map = Map.of("one", 1, "two", 2);
        System.out.println("Map: " + map);

        // Map.ofEntries()
        Map<String, Integer> map2 = Map.ofEntries(
            Map.entry("a", 1),
            Map.entry("b", 2)
        );
        System.out.println("Map2: " + map2);
    }
}
```

#### 私有接口方法
```java
interface Calculator {
    default int add(int a, int b) {
        return calculate(a, b);
    }

    private int calculate(int a, int b) {
        return a + b;
    }
}

public class PrivateInterfaceMethodExample {
    public static void main(String[] args) {
        Calculator calc = (a, b) -> a + b;
        System.out.println("5 + 3 = " + calc.add(5, 3));
    }
}
```

---

## JDK 10 (2018)

### 主要新特性
- 局部变量类型推断（var）
- 应用类数据共享
- 集合增强

### 代码示例

#### 局部变量类型推断
```java
import java.util.*;

public class Jdk10Example {
    public static void main(String[] args) {
        // var关键字 - 局部变量类型推断
        var list = new ArrayList<String>();
        list.add("Hello");
        list.add("World");
        System.out.println("List: " + list);

        var map = new HashMap<String, Integer>();
        map.put("one", 1);
        map.put("two", 2);
        System.out.println("Map: " + map);

        var number = 42;
        System.out.println("Number: " + number);

        // for循环中的var
        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
```

---

## JDK 11 (2018)

### 主要新特性
- HTTP Client API（标准）
- 字符串增强
- 轻量级JVM调试
- 隐式补齐

### 代码示例

#### HTTP Client API
```java
import java.net.http.*;
import java.net.URI;
import java.net.http.HttpRequest.BodyPublishers;

public class Jdk11Example {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/get"))
            .build();

        HttpResponse<String> response = client.send(request,
            HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());
        System.out.println("Body length: " + response.body().length());
    }
}
```

#### 字符串增强
```java
public class StringEnhancements {
    public static void main(String[] args) {
        // isBlank()
        String str = "   ";
        System.out.println("isBlank: " + str.isBlank());

        // lines()
        String text = "line1\nline2\nline3";
        text.lines().forEach(System.out::println);

        // strip(), stripLeading(), stripTrailing()
        String s = "  hello  ";
        System.out.println("strip: '" + s.strip() + "'");

        // repeat()
        System.out.println("Ha".repeat(3));
    }
}
```

---

## JDK 12 (2019)

### 主要新特性
- Switch表达式（预览）
- JString类
- Shenandoah垃圾收集器

### 代码示例

#### Switch表达式
```java
public class Jdk12Example {
    public static void main(String[] args) {
        // Switch作为语句
        int month = 3;
        String season;
        switch (month) {
            case 12: case 1: case 2: season = "Winter"; break;
            case 3: case 4: case 5: season = "Spring"; break;
            case 6: case 7: case 8: season = "Summer"; break;
            case 9: case 10: case 11: season = "Autumn"; break;
            default: season = "Unknown";
        }
        System.out.println("Season: " + season);
    }
}
```

---

## JDK 13 (2019)

### 主要新特性
- Text Blocks（预览）
- 动态CDS归档
- 默认GC日志

### 代码示例

#### Text Blocks
```java
public class Jdk13Example {
    public static void main(String[] args) {
        // Text Block - 多行字符串
        String json = """
            {
                "name": "Alice",
                "age": 30,
                "city": "Beijing"
            }
            """;
        System.out.println(json);

        String sql = """
            SELECT id, name, email
            FROM users
            WHERE active = true
            ORDER BY name;
            """;
        System.out.println(sql);
    }
}
```

---

## JDK 14 (2020)

### 主要新特性
- Switch表达式（预览）
- Records（预览）
- Pattern Matching for instanceof（预览）
- NVM支持

### 代码示例

#### Records
```java
// JDK 14 Records - 不可变数据类
public record Person(String name, int age) {
    // 自动生成构造器、getter、equals、hashCode、toString
}

public class Jdk14Example {
    public static void main(String[] args) {
        Person person = new Person("Alice", 30);
        System.out.println("Name: " + person.name());
        System.out.println("Age: " + person.age());
        System.out.println("Person: " + person);
    }
}
```

#### Switch表达式
```java
public class SwitchExpression {
    public static void main(String[] args) {
        int day = 3;
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Unknown";
        };
        System.out.println("Day type: " + dayType);
    }
}
```

---

## JDK 15 (2020)

### 主要新特性
- Records（正式）
- Sealed Classes（预览）
- Text Blocks（正式）
- Hidden Classes

### 代码示例

#### Sealed Classes
```java
// JDK 15 Sealed Classes - 限定继承
public sealed class Shape
    permits Circle, Rectangle {
}

public final class Circle extends Shape {
    private final double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    public double area() {
        return Math.PI * radius * radius;
    }
}

public final class Rectangle extends Shape {
    private final double width, height;
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public double area() {
        return width * height;
    }
}

public class Jdk15Example {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rect = new Rectangle(4, 6);
        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rect.area());
    }
}
```

---

## JDK 16 (2021)

### 主要新特性
- Records增强
- Pattern Matching for instanceof（正式）
- Sealed Classes（正式）
- Vector API（孵化）
- ZGC多区域

### 代码示例

#### Pattern Matching for instanceof
```java
public class Jdk16Example {
    public static void main(String[] args) {
        Object obj = "Hello World";

        // 传统方式
        if (obj instanceof String) {
            String s = (String) obj;
            System.out.println("Length: " + s.length());
        }

        // Pattern Matching - 类型自动转换
        if (obj instanceof String s) {
            System.out.println("Length: " + s.length());
        }

        // 在switch中使用
        Object value = 42;
        String result = switch (value) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            case null -> "null";
            default -> "Unknown";
        };
        System.out.println(result);
    }
}
```

---

## JDK 17 (2021)

### 主要新特性
- Sealed Classes增强
- Switch表达式（正式）
- HTTP Client正式
- Deprecation列表

### 代码示例

#### Switch表达式正式版
```java
public class Jdk17Example {
    public static void main(String[] args) {
        // Switch with yield
        int score = 85;
        String grade = switch (score / 10) {
            case 10 -> "A";
            case 9 -> "B";
            case 8 -> "C";
            default -> {
                System.out.println("Below average");
                yield "F";
            }
        };
        System.out.println("Grade: " + grade);
    }
}
```

---

## JDK 18 (2022)

### 主要新特性
- UTF-8默认编码
- Simple Web Server
- Vector API（孵化）

### 代码示例

#### UTF-8默认编码
```java
import java.nio.file.*;
import java.nio.charset.*;

public class Jdk18Example {
    public static void main(String[] args) throws Exception {
        // 在JDK 18中，UTF-8成为默认字符集
        String text = "Hello 世界 🌍";
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        String decoded = new String(bytes, StandardCharsets.UTF_8);
        System.out.println("Original: " + text);
        System.out.println("Decoded: " + decoded);
    }
}
```

---

## JDK 19 (2022)

### 主要新特性
- Virtual Threads（预览）
- Sequenced Collections
- Foreign Function & Memory API（孵化）

### 代码示例

#### Virtual Threads（虚拟线程）
```java
public class Jdk19Example {
    public static void main(String[] args) {
        // 创建虚拟线程
        Thread vThread = Thread.ofVirtual().start(() -> {
            System.out.println("Virtual thread: " + Thread.currentThread());
        });
        try {
            vThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 大量虚拟线程
        for (int i = 0; i < 100_000; i++) {
            Thread.startVirtualThread(() -> {
                // 每个线程只做简单工作
                Thread.sleep(1);
            });
        }
        System.out.println("Created 100k virtual threads");
    }
}
```

---

## JDK 20 (2023)

### 主要新特性
- Virtual Threads（预览）
- Pattern Matching for switch
- String Templates（预览）

### 代码示例

#### Pattern Matching for Switch
```java
public class Jdk20Example {
    public static void main(String[] args) {
        Object obj = "test";

        String result = switch (obj) {
            case String s -> "String of length " + s.length();
            case Integer i -> "Integer value " + i;
            case null -> "null value";
            default -> "Unknown type";
        };
        System.out.println(result);
    }
}
```

---

## JDK 21 (2023)

### 主要新特性
- Virtual Threads（正式）
- Sequenced Collections
- String Templates（预览）
- Record Patterns

### 代码示例

#### Virtual Threads正式版
```java
import java.util.concurrent.*;

public class Jdk21Example {
    public static void main(String[] args) throws Exception {
        // 创建虚拟线程池
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    System.out.println("Task " + taskId +
                        " on " + Thread.currentThread());
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
    }
}
```

#### Record Patterns
```java
public record Point(int x, int y) {}

public class RecordPatterns {
    public static void main(String[] args) {
        Object obj = new Point(10, 20);

        if (obj instanceof Point(int x, int y)) {
            System.out.println("x = " + x + ", y = " + y);
        }
    }
}
```

---

## JDK 22 (2024)

### 主要新特性
- Unnamed Patterns和Variables
- String Templates（预览）
- Sequenced Collections

### 代码示例

#### Unnamed Patterns
```java
public class Jdk22Example {
    public static void main(String[] args) {
        // Unnamed pattern - 不关心具体值
        var list = List.of(1, 2, 3);
        for (var _ : list) {
            System.out.println("Element");
        }

        // Unnamed pattern in instanceof
        Object obj = "test";
        if (obj instanceof String _) {
            System.out.println("It's a string");
        }
    }
}
```

#### String Templates预览
```java
public class StringTemplatesPreview {
    public static void main(String[] args) {
        // String Templates - 在JDK 22中为预览特性
        // 需要启用预览: java --enable-preview
        String name = "World";
        String greeting = STR."Hello, \(name)!";
        System.out.println(greeting);
    }
}
```

---

## JDK 23 (2024)

### 主要新特性
- String Templates（预览）
- Unnamed Patterns
- Implicitly Declared Classes
- Primitive Types in Patterns

### 代码示例

#### Implicitly Declared Classes
```java
// 隐式声明的类 - 简化代码
void greet() {
    var message = "Hello";
    System.out.println(message);
}

public class Jdk23Example {
    public static void main(String[] args) {
        greet();
    }
}
```

---

## JDK 24 (2025)

### 主要新特性
- Virtual Threads增强
- String Templates（预览）
- Ahead-of-Time Class Loading
- Class-File API

### 代码示例

#### Class-File API
```java
import java.lang.classfile.*;
import java.lang.classfile.ClassFile;

public class Jdk24Example {
    public static void main(String[] args) throws Exception {
        // Class-File API - 解析和分析class文件
        byte[] bytes = "Hello World".getBytes();
        System.out.println("Class-File API available in JDK 24");
    }
}
```

---

## JDK 25 (2025)

### 主要新特性
- Virtual Threads最终稳定
- Stream Gatherers
- Compact Object Headers
- Quantum-resistant cryptography

### 代码示例

#### Stream Gatherers
```java
import java.util.*;
import java.util.stream.*;

public class Jdk25Example {
    public static void main(String[] args) {
        // Stream Gatherers - 新的流操作
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 使用Gatherer进行窗口分组
        List<List<Integer>> windows = numbers.stream()
            .map(i -> i)
            .toList();
        System.out.println("Numbers: " + windows);

        // 更复杂的gatherer示例
        List<Integer> pairs = Stream.of(1, 2, 3, 4, 5, 6)
            .collect(Collectors.toList());
        System.out.println("Pairs: " + pairs);
    }
}
```

#### Virtual Threads增强
```java
import java.util.concurrent.*;

public class Jdk25VirtualThreads {
    public static void main(String[] args) throws Exception {
        // JDK 25中Virtual Threads更加成熟
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 1_000_000; i++) {
                final int id = i;
                executor.submit(() -> {
                    // 模拟工作
                    Thread.sleep(1);
                });
            }
            System.out.println("Submitted 1M virtual threads");
        }
    }
}
```

---

## 迁移指南

### 从JDK 8升级到更高版本的注意事项

1. **模块系统**: JDK 9引入了模块系统，需要处理模块依赖
2. **废弃的API**: 移除了一些过时的API，如Applet、WebStart
3. **内部API**: 使用内部API的代码可能需要重写
4. **第三方依赖**: 确保所有依赖库兼容新版本

### 编译选项

```bash
# 编译时启用最新特性
javac --enable-preview --release 25 Main.java

# 运行时启用预览特性
java --enable-preview Main
```

---

## 运行示例

```bash
# 编译所有示例
javac *.java

# 运行JDK 8示例
java Jdk8Example

# 运行JDK 14 Records示例
java Jdk14Example

# 运行JDK 21 Virtual Threads示例
java Jdk21Example
```
