# Java Variables — Printing Variables

## Printing Variables

In Java, we can use the `println()` or `print()` methods to print the values of variables.

To print a variable's value, we simply write its name inside the method without any additional characters.

For example:

```java
String name = "Asadbek";
System.out.println(name);
```

In this example, the value of the `name` variable, which is `Asadbek`, is printed to the screen.

The same approach works with numeric variables as well. For example:

```java
int a = 10;
System.out.println(a);
```

This prints the value of the `a` variable.

## The Two Meanings of the `+` Operator

There is an important detail related to the `+` operator. It has two different meanings in Java:

1. It is used to concatenate (join) strings.
2. It is used for arithmetic addition of numeric values.

We need to be careful when using this operator in certain situations.

Consider the following example:

```java
int a = 6;
int b = 4;

System.out.println("answer: " + a + b);
```

In this situation, the output will be:

```text
answer: 64
```

The reason is that Java first concatenates the value of `a` with the `"answer: "` string, treating the value as text. Then it concatenates the value of `b` as well. As a result, both numeric values become part of the resulting string rather than being added arithmetically.

To avoid this situation, we need to use parentheses:

```java
int a = 6;
int b = 4;

System.out.println("answer: " + (a + b));
```

In this case, Java first evaluates the expression inside the parentheses using arithmetic addition. Then it concatenates the result with the `"answer: "` string.

The output will be:

```text
answer: 10
```

## Independent Practical Work

### Student Information and Basic Arithmetic

As part of the practical exercise, I independently wrote a Java program to declare variables of different data types and print their values.

**Source code (`Main.java`):**

```java
public class Main {

    public static void main(String[] args) {

        String first_name = "Asadbek";
        String last_name = "Masharipov";
        int age = 22;
        boolean isBachelor = true;

        int num1 = 12;
        int num2 = 22;

        System.out.print("first name: ");
        System.out.println(first_name);

        System.out.print("last_name: ");
        System.out.println(last_name);

        System.out.println("age: " + age);
        System.out.println("is Bachelor: " + isBachelor);

        System.out.println("num1 + num2 = " + (num1 + num2));
        System.out.println("num1 * num2 = " + num1 * num2);
    }
}
```

### Program Output

```text
first name: Asadbek
last_name: Masharipov
age: 22
is Bachelor: true
num1 + num2 = 34
num1 * num2 = 264
```

### Code Analysis

The program demonstrates the practical use of variables and printing methods in Java.

- **String variables:** `first_name` and `last_name` store textual information.
- **Integer variables:** `age`, `num1`, and `num2` store integer values.
- **Boolean variable:** `isBachelor` stores a boolean value (`true`).

The program also demonstrates the difference between `print()` and `println()`.

- `print()` displays output without automatically moving to a new line.
- `println()` displays output and then moves to a new line.

Finally, arithmetic operations are performed using the numeric variables:

- Addition: `num1 + num2` produces `34`.
- Multiplication: `num1 * num2` produces `264`.

Parentheses are used in the addition expression to ensure that the arithmetic operation is evaluated before string concatenation.

In the multiplication expression, parentheses are not necessary because the multiplication operator (`*`) has higher precedence than the addition operator (`+`). Therefore, Java performs the multiplication first.

### Compilation and Execution

The program was successfully compiled and executed using the terminal:

```bash
javac Main.java
java Main
```

This practical exercise helped me understand how to declare variables of different data types, access their values, print them, and use arithmetic operators together with string concatenation.
