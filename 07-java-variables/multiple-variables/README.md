# Declare Multiple Variables

## 1. Declaring Multiple Variables in One Statement

In Java, it is possible to declare multiple variables of the same data type in a single line using commas (`,`).

For example, instead of writing three separate statements:

```java
int a;
int b;
int c;
```

We can declare all three variables in one statement:

```java
int a, b, c;
```

This approach is relatively more convenient and makes the source code shorter. It is one of the useful features of the Java language.

## 2. Assigning the Same Value to Multiple Variables

Java also provides a convenient way to assign the same value to multiple variables using chained assignment.

For example:

```java
int x, y, z;
x = y = z = 12;
```

As a result of executing this statement, all three variables (`x`, `y`, and `z`) receive the same value: `12`.

This is another useful feature of Java source code.

## 3. Data Types

These capabilities are not limited to the `int` data type. The same approach can also be used with other Java data types.

## 4. Practical Example

In this example, three `int` variables are declared in a single statement. Then, the same value (`25`) is assigned to all three variables using chained assignment.

### Main.java

```java
public class Main {

    public static void main(String[] args) {

        int a, b, c;
        a = b = c = 25;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}
```

### Program Output

```text
a = 25
b = 25
c = 25
```

## 5. Code Analysis

- `int a, b, c;` — declares three variables of the same data type (`int`) in one statement.
- `a = b = c = 25;` — uses chained assignment to assign the value `25` to all three variables.
- `System.out.println()` — prints each variable and its assigned value to the console.

## Conclusion

Java allows multiple variables of the same data type to be declared in a single statement. It also supports chained assignment, which makes it possible to assign the same value to multiple variables in one statement.
