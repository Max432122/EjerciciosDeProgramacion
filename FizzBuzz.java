package org.example.FizzBuzz;

public class FizzBuzz {
    public static void main(String[] args) {
        int count = 1;

        do {
            if (count % 3 == 0 && count % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (count % 3 == 0) {
                System.out.println("Fizz");
            } else if (count % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(count);
            }

            count++;
        } while (count <= 50);
    }
}
