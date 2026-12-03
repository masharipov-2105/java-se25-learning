# Print Text

In Java, we can use the `println()` or `print()` methods to output values to the screen.

The main difference between these two methods is that `println()` adds a new line after printing, while `print()` does not add a new line.

To print text, the text must be enclosed in double quotes (`"`). For example:

```java
System.out.println("Hello World!");
```

Instead of:

```java
System.out.println(Hello World!);
```

The second example produces a compilation error because the text is not enclosed in double quotes.

## Code Analysis

In this exercise, I used both `print()` and `println()` methods.

```java
System.out.print("My ");
System.out.print("Java ");
System.out.print("Learning ");
System.out.println("Journey");
```

I printed the first sentence using multiple `print()` statements because it contained the fewest words among the given sentences. This allowed me to use fewer `print()` statements.

The remaining sentences were printed using `println()`.

This exercise helped me understand the difference between `print()` and `println()` in practice.
