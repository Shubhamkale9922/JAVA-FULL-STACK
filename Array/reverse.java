package Array;

class Example {
    static int count = 0;  // Shared by all objects

    void increment() {
        count++; // Changes affect all objects
    }
}

public class reverse {
    public static void main(String[] args) {
        Example obj1 = new Example();
        Example obj2 = new Example();

        obj1.increment();
        obj2.increment();

        System.out.println(Example.count); // Output: 2 (Same for all)
    }
}
