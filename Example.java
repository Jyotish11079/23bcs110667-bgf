import java.util.HashSet;

public class Example {
    public static void main(String[] args) {
        HashSet<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple");  // duplicate, won't be added

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
