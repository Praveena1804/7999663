public class BytecodeDemo {
    public int add(int a, int b) {
        return a + b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        BytecodeDemo obj = new BytecodeDemo();

        int sum = obj.add(5, 3);
        int product = obj.multiply(5, 3);

        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);
    }
}
