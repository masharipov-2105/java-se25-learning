# Java Syntax

## Code Blocks `{ }`

In Java, code is written inside curly braces `{ }`. These braces define code blocks that belong to specific structures.

For example:

- `class { }` contains the code that makes up a class.
- `public void method() { }` contains the code that makes up a method.

## Semicolon `;`

Java statements generally end with a semicolon (`;`).

For example:

```java
int a = 3;
String name = "Asadbek";
```

However, the closing curly brace of a class or method does not normally require a semicolon.

In some cases, a semicolon can appear after a closing curly brace, depending on the structure. For example, when declaring an anonymous class as part of a variable assignment.

## Printing Output

Java provides `System.out.println()` and `System.out.print()` for printing output.

- `System.out.println()` prints the result and then moves to a new line.
- `System.out.print()` prints the result without moving to a new line.

### Examples

```java
System.out.println("Hello World!"); // This statement prints the result and then moves to a new line.
System.out.print("Hello World!"); // This statement prints the result without moving to a new line.
```

An empty `println()` can also be used to move to a new line:

```java
System.out.println(); // new line
```

## Independent Coding Practice

I independently wrote the following code to practice the concepts I learned:

```java
public class Main {

    public static void main(String[] args) {

        System.out.println("Hello World!"); // This statement prints the result and then moves to a new line.
        System.out.print("Hello world!"); // This statement prints the result without moving to a new line.

        System.out.println(); // new line

        System.out.print("Hello");
        System.out.print(" ");
        System.out.print("World!");
        System.out.println(); // new line
    }
}
```
