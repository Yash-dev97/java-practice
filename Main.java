import java.util.ArrayList;

class Main{
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        // Autoboxing: primitive int automatically converted to Integer
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        int sum = 0;

        // Unboxing: Integer automatically converted to int for sum
        for (Integer num : numbers) {
            sum += num;
        }

        System.out.println("Sum of integers using autoboxing and unboxing: " + sum);
    }
}
