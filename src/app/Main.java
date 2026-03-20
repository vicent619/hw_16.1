package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };
        //або (a, b) -> a + b;
        //або Integer::sum;
        //залишив так, щоб була повна ручна реалізація
        System.out.println("MathOperation (addition): " + addition.operate(5, 3));

        StringManipulator toUpper = s -> s.toUpperCase();
        // або String::toUpperCase;
        //теж залишив ручну реалізацію
        System.out.println("Uppercase: " + toUpper.manipulate("hello world"));

        Function<String, Integer> upperCountFunction = StringListProcessor::countUppercase;
        System.out.println("Uppercase count: " + upperCountFunction.apply("HeLlO WoRlD"));

        Supplier<Integer> randomSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);
        System.out.println("Random number: " + randomSupplier.get());
    }
}
