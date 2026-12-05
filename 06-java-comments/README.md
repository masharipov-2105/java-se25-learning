# Java Comments

## What are Comments?

Comments in Java are special texts written inside the source code. Although they are part of the source code, they are ignored by the compiler during compilation.

Comments are mainly used to document code and explain it in more detail. They can also be used to temporarily disable parts of the code during development.

There are two main types of comments in Java:

### 1. Single-line Comments

Single-line comments use the `//` symbol. Everything written after this symbol on the same line is treated as a comment.

### 2. Multi-line Comments

Multi-line comments use `/*` to mark the beginning and `*/` to mark the end of the comment. They are useful for writing longer explanations across multiple lines.

Comments are ignored by the compiler. Therefore, even code containing syntax errors will not cause compilation errors if it is placed inside a comment.

## Practical Example

I wrote the following Java program to practice using comments:

```java
public class Main {

    public static void main() {

        // This is a first comment text
        System.out.println("My name is Asadbek");

        /*
            This
            is
            multi
            line
            comment
        */

        System.out.println(25 * 4); // equals 100
        // System.out.println(Hello World);
    }
}
```

### Code Explanation

- I used a single-line comment to write a short explanation.
- I used a multi-line comment to write text across several lines.
- I added a comment at the end of a statement to explain its result.
- I temporarily disabled a `System.out.println()` statement by placing it inside a comment.
- I also placed an intentionally incorrect Java statement inside a comment to demonstrate that the compiler ignores it.

### Program Output

```text
My name is Asadbek
100
```

### Compilation and Execution

I compiled and executed the program using the terminal:

```bash
javac Main.java
java Main
```

The program compiled successfully and produced the expected output.
