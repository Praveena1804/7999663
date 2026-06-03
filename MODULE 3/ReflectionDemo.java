import java.lang.reflect.*;

// Sample class to test reflection
class Sample {
    public void greet() {
        System.out.println("Hello from greet method!");
    }

    public int add(int a, int b) {
        return a + b;
    }
}

public class ReflectionDemo {
    public static void main(String[] args) throws Exception {

        // Step 1: Load class dynamically
        Class<?> cls = Class.forName("Sample");

        // Step 2: Get all methods
        Method[] methods = cls.getDeclaredMethods();

        System.out.println("Methods in class:");

        // Step 3: Print method names and parameters
        for (Method m : methods) {
            System.out.print(m.getName() + "(");

            Class<?>[] params = m.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                System.out.print(params[i].getSimpleName());
                if (i < params.length - 1)
                    System.out.print(", ");
            }

            System.out.println(")");
        }

        // Step 4: Create object dynamically
        Object obj = cls.getDeclaredConstructor().newInstance();

        // Step 5: Invoke method without direct reference

        // Invoke greet()
        Method greetMethod = cls.getMethod("greet");
        greetMethod.invoke(obj);

        // Invoke add(int, int)
        Method addMethod = cls.getMethod("add", int.class, int.class);
        Object result = addMethod.invoke(obj, 10, 20);

        System.out.println("Result of add: " + result);
    }
}