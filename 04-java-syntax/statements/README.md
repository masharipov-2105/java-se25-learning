# Java Statements

## My Understanding

A Java Statement can be understood as an instruction in Java source code that represents a specific, complete meaning and tells the program what to do.

Statements are divided into several types. Conditional statements, iteration statements (loops), try-catch statements, and others are all considered statements.

One simple example is:

```java
int age = 18;
```

This is a statement. It instructs the program to declare an `int` variable named `age` and assign the value `18` to it.

Another example is:

```java
System.out.println("Text");
```

This is also a statement. It instructs the program to print the text `"Text"` to the console.

In general, a statement represents a specific and complete instruction in a Java program.

## Practical Implementation

For this practical task, I wrote a simple Java program that declares three variables and prints their values to the console.

### Main.java

```java
public class Main {

    public static void main(String[] args) {

        String name = "Alex";
        int age = 18;
        boolean isStudent = true;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Student status: " + isStudent);
    }
}
```

### Program Output

```text
Name: Alex
Age: 18
Student status: true
```

### Statement Analysis

The program contains a total of **6 statements**.

- The first three statements are instructions for declaring variables and assigning values to them.
- The remaining three statements are instructions for printing the values of those variables to the console.

This practical task helped me understand how different statements perform different operations within a Java program.
