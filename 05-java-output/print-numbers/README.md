# Print Numbers

In Java, we can use both the `println()` and `print()` methods to print numbers on the screen.

Unlike text, numbers do not need to be enclosed in double quotation marks. We can simply write the numbers themselves.

We can also perform arithmetic operations directly inside the `println()` and `print()` methods. These operations are evaluated, and their results are printed on the screen.

For example:

```java
System.out.println(6 + 3);
```

The output will be:

```text
9
```

## Practical Exercise

In this exercise, I practiced printing numerical values and performing arithmetic operations directly inside the `println()` and `print()` methods.

I also used mathematical formulas to calculate the results of several expressions.

### Main.java

```java
public class Main {

    public static void main(String[] args) {

        System.out.println("(7^2 - 5^2) = " + ((7 - 5) * (7 + 5)));
        System.out.println("(5 + 4)^2 = " + ((5*5) + (2*5*4) + (4*4)));
        System.out.print("(9^3 - 4^3) = " + (9 - 4) * ((9*9) + (9*4) + (4*4)));
        System.out.println(); // new line
        System.out.println(20 * 3 + 2);

    }
}
```

### Output

```text
(7^2 - 5^2) = 24
(5 + 4)^2 = 81
(9^3 - 4^3) = 665
62
```
